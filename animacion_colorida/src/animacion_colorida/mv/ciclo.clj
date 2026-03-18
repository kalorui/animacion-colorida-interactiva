(ns animacion-colorida.mv.ciclo
  (:require [animacion-colorida.mv.pila :refer :all])
  (:gen-class))

(def loop-sin-cerrar "Loop sin cerrar.")
(def loop-overflow "Loop stack overflow.")

(defn buscar-corchete-cierre [codigo pos-inicio]
  (loop [idx (inc pos-inicio)
         nivel 1]
    (cond
      (>= idx (count codigo))
      (throw (Exception. loop-sin-cerrar))

      (= (get codigo idx) \[)
      (recur (inc idx) (inc nivel))

      (= (get codigo idx) \])
      (if (= nivel 1)
        idx
        (recur (inc idx) (dec nivel)))

      :else
      (recur (inc idx) nivel))))

(defn op-inicio-loop [estado codigo]
  (let [pila-datos (:pila-datos estado)]
    (if (empty? pila-datos)
      (throw (Exception. underflow)) ; error: stack underflow

      (let [a (peek pila-datos)
            estado-sin-a (update estado :pila-datos pop)
            idx (:idx estado)
            pila-loop (:pila-loop estado)]

        (if (>= (count pila-loop) 8)
          (throw (Exception. loop-overflow)) ; error: loop stack overflow

          (if (pos? a)
            (-> estado-sin-a
                (update :pila-loop conj {:pos (inc idx), :contador a})
                (update :idx inc))

            (let [pos-cierre (buscar-corchete-cierre codigo idx)]
              (-> estado-sin-a
                  (assoc :idx (inc pos-cierre))))))))))

(defn op-fin-loop [estado]
  (let [pila-loop (:pila-loop estado)]
    (if (empty? pila-loop)
      (throw (Exception. loop-sin-cerrar)) ; error: ] sin [

      (let [loop-actual (peek pila-loop)
            contador-actual (:contador loop-actual)
            contador-decrementado (dec contador-actual)]

        (if (pos? contador-decrementado)
          (-> estado
              (update :pila-loop pop)
              (update :pila-loop conj
                      (assoc loop-actual :contador contador-decrementado))
              (assoc :idx (:pos loop-actual)))

          (-> estado
              (update :pila-loop pop)
              (update :idx inc)))))))