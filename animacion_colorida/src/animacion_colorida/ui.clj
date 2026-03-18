(ns animacion-colorida.ui
  (:gen-class)
  (:require [animacion-colorida.maquina-virtual :as mv])
  (:import
   [javax.swing JFrame JTextField JLabel JPanel]
   [java.awt BorderLayout Graphics Dimension]
   [javax.swing.event DocumentListener DocumentEvent]
   [javax.swing.text Document]
   [java.awt.image BufferedImage]
   [javax.swing SwingUtilities]))

;; --- Estado de la UI ---

(def imagen-actual
  "Un atom que guarda la BufferedImage del frame actual."
  (atom nil))

(def animacion-en-curso
  "Un atom que guarda el 'future' de la animacion actual, para poder cancelarlo"
  (atom nil))

;;

(defn- generar-fila
  "Calcula (en un solo hilo) todos los 256 píxeles de una fila 'y'."
  [codigo t y]
  (mapv (fn [x] (mv/calcular-pixel codigo x y t))
        (range 256)))

(defn- generar-chunk
  "Calcula un pedazo de filas, en un solo hilo."
  [codigo t chunk-de-filas]
  (mapv (fn [y] (generar-fila codigo t y)) chunk-de-filas))

(defn generar-cuadro
  "Calcula todos los pixeles de un cuadro (t) en paralelo usando pmap por CHUNKS."
  [codigo t]
  (let [;; Obtenemos el número de procesadores
        n-cores (.availableProcessors (Runtime/getRuntime))
        filas (range 256)
        ;; Dividimos las 256 filas en 'n-cores' pedazos
        chunk-size (max 1 (int (Math/ceil (/ 256 n-cores))))
        chunks (partition-all chunk-size filas)]

    (->> chunks
         ;; map solo se llama 'n-cores' veces
         (pmap (fn [chunk] (generar-chunk codigo t chunk)))
         (apply concat)
         (vec))))

(defn convertir-a-imagen
  "Convierte una matriz de pixeles [R G B] a una BufferedImage"
  [matriz-pixeles]
  (let [img (BufferedImage. 256 256 BufferedImage/TYPE_INT_RGB)]
    (doseq [y (range 256)
            x (range 256)]
      (let [[r g b] (get-in matriz-pixeles [y x])
            color-int (bit-or (bit-shift-left r 16)
                              (bit-shift-left g 8)
                              b)]
        (.setRGB img x y color-int)))
    img))

(defn iniciar-animacion
  "Lanza un hilo (future) para calcular y mostrar la animacion completa"
  [codigo lbl-estado panel-anim]
  (when-let [anim-actual @animacion-en-curso]
    (future-cancel anim-actual))

  (when-not (empty? codigo)
    (let [nuevo-future
          (future
            (try
              (loop [t 0]
                (when (< t 256)
                  (let [tiempo-inicio (System/currentTimeMillis)
                        matriz (generar-cuadro codigo t)
                        img (convertir-a-imagen matriz)]

                    (SwingUtilities/invokeLater
                     (fn []
                       (.setText lbl-estado (str "t = " t))
                       (reset! imagen-actual img)
                       (.repaint panel-anim)))

                    (let [tiempo-calculo (- (System/currentTimeMillis) tiempo-inicio)
                          tiempo-sleep (- 100 tiempo-calculo)]
                      (when (> tiempo-sleep 0)
                        (Thread/sleep tiempo-sleep))))

                  (when-not (Thread/interrupted)
                    (recur (inc t)))))

              (SwingUtilities/invokeLater
               (fn [] (.setText lbl-estado "Animación completada.")))

              (catch java.util.concurrent.CancellationException _
                (SwingUtilities/invokeLater
                 (fn [] (.setText lbl-estado "Animación cancelada."))))
              (catch InterruptedException _
                (SwingUtilities/invokeLater
                 (fn [] (.setText lbl-estado "Animación cancelada."))))
              (catch Exception e
                (let [root-exception (if (.getCause e) (.getCause e) e)
                      error-message (.getMessage root-exception)]
                  (SwingUtilities/invokeLater
                   (fn [] (.setText lbl-estado (str "Error: " error-message))))))))]

      (reset! animacion-en-curso nuevo-future))))


;; --- Funciones de Creación de UI (en hilo de Swing) ---

(defn crear-panel-animacion [] 
  (let [panel (proxy [JPanel] []
                (paintComponent [^Graphics g]
                  (proxy-super paintComponent g)
                  (when-let [img @imagen-actual]
                    (.drawImage g img 0 0 nil))))

        pref-size (Dimension. 256 256)]

    (.setPreferredSize panel pref-size)
    panel))

(defn- trigger-animacion
  [^Document doc lbl-estado panel-anim]
  (let [codigo (.toUpperCase (.getText doc 0 (.getLength doc)))]

    (if (empty? codigo)
      (do
        (when-let [anim-actual @animacion-en-curso]
          (future-cancel anim-actual))
        (.setText lbl-estado "Ingrese código para comenzar."))
      (iniciar-animacion codigo lbl-estado panel-anim))))


(defn crear-ventana
  "Crea y muestra la ventana principal de la aplicacion"
  [codigo-inicial]
  (let [frame (JFrame. "Animacion Colorida")
        txt-codigo (JTextField. codigo-inicial)
        lbl-estado (JLabel. "Ingrese codigo para comenzar.")
        panel-anim (crear-panel-animacion)

        listener (reify DocumentListener
                   (insertUpdate [_ _e]
                     (trigger-animacion (.getDocument txt-codigo) lbl-estado panel-anim))
                   (removeUpdate [_ _e]
                     (trigger-animacion (.getDocument txt-codigo) lbl-estado panel-anim))
                   (changedUpdate [_ _e]
                     (trigger-animacion (.getDocument txt-codigo) lbl-estado panel-anim)))]

    (.addDocumentListener (.getDocument txt-codigo) listener)

    (.setLayout frame (BorderLayout.))
    
    (.add frame txt-codigo BorderLayout/NORTH)
    (.add frame lbl-estado BorderLayout/CENTER)
    (.add frame panel-anim BorderLayout/SOUTH) 

    (.setResizable frame false)

    (.setDefaultCloseOperation frame JFrame/EXIT_ON_CLOSE)
    (.pack frame)
    (.setVisible frame true)

    (when codigo-inicial
      (iniciar-animacion (.toUpperCase codigo-inicial) lbl-estado panel-anim))))


(defn -main
  "Funcion principal que incia la aplicacion"
  [& args]
  (SwingUtilities/invokeLater
   (fn [] (crear-ventana (first args)))))