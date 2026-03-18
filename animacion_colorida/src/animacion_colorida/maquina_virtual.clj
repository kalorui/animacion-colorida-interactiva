(ns animacion-colorida.maquina-virtual
  (:gen-class)
  (:require [animacion-colorida.mv.pila :refer :all])
  (:require [animacion-colorida.mv.aritmetica :refer :all])
  (:require [animacion-colorida.mv.basicas :refer :all])
  (:require [animacion-colorida.mv.logica :refer :all])
  (:require [animacion-colorida.mv.ciclo :refer :all]))

(def mensaje-rgb-invalido "RGB NO VALIDO")
(def codigo-desconocido "Código desconocido: ")
(def conjunto-op-pila #{\X \Y \T \N})
(def conjunto-op-arimetica #{\+ \- \*})
(def conjunto-op-bits #{\^ \& \|})
(def conjunto-op-logicos #{\= \> \<})
(defn estado-inicial []
  {:idx 0 :M 0 :pila-datos [] :pila-loop []})

(defn operar [estado codigo coord-x coord-y tiempo]
  (let [operando (get codigo (:idx estado)) ;XYT+, idx = 3
        nuevo-estado (cond
                       (contains? conjunto-op-pila operando) (apilar-dato estado operando coord-x coord-y tiempo)
                       (contains? conjunto-op-arimetica operando) (aplicar-operacion-binaria estado (obtener-funcion-matematica operando))
                       (contains? conjunto-op-bits operando) (aplicar-operacion-binaria estado (obtener-funcion-bits operando))
                       (contains? conjunto-op-logicos operando) (aplicar-operacion-binaria estado (obtener-funcion-logica operando))
                       (= operando \/) (op-div estado)
                       (= operando \%) (op-mod estado)
                       (= operando \C) (clamp estado)
                       (= operando \D) (apilar estado (ver-tope estado))
                       (= operando \P) (desapilar estado)
                       (= operando \S) (intercambiar-dos-ultimos estado)
                       (= operando \R) (rotar-tres-ultimos estado)
                       (= operando \M) (op-m estado)
                       (= operando \!) (op-exclamacion estado)
                       (= operando \[) (op-inicio-loop estado codigo)
                       (= operando \]) (op-fin-loop estado)
                       (Character/isDigit operando) (op-number estado (Character/digit operando 10))
                       :else (throw (Exception. (str codigo-desconocido operando))))]
    ; solo incrementama si las operaciones de ciclo no modificaron idx
    (if (= (:idx estado) (:idx nuevo-estado))
      (update nuevo-estado :idx inc)
      nuevo-estado)))

(defn extraer-resultado [pila]
  (vec (take-last 3 (into [0 0 0] pila))))

(defn estan-en-rango? [pixeles]
  (every? #(and (>= % 0) (<= % 255)) pixeles))

(defn calcular-pixel [codigo coord-x coord-y tiempo]
  (loop [estado (estado-inicial)]
    (cond
      (:finalizacion-anticipada estado) (retornar-condicion-division estado)

      (>= (:idx estado) (count codigo))
      (let [resultado (extraer-resultado (:pila-datos estado))]
        (if (estan-en-rango? resultado)
          resultado
          (throw (Exception. mensaje-rgb-invalido))))

      :else
      (recur (operar estado codigo coord-x coord-y tiempo)))))