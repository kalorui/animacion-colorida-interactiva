(ns animacion-colorida.mv.basicas
  (:gen-class)
  (:require [animacion-colorida.mv.pila :refer :all]))

(defn apilar-dato [estado codigo coord-x coord-y tiempo]
  (cond
    (= codigo \X) (apilar estado coord-x)
    (= codigo \Y) (apilar estado coord-y)
    (= codigo \T) (apilar estado tiempo)
    (= codigo \N) (apilar estado 0)))

(defn op-number [estado numero]
  (if (empty? (:pila-datos estado))
    (throw (Exception. underflow))
    (let [tope (peek (:pila-datos estado))]
      (update estado :pila-datos (fn [pila]
                                   (conj (pop pila) (+ (* tope 10) numero)))))))

(defn clamp [estado]
  (update estado :pila-datos
          (fn [pila]
            (if (empty? pila)
              (throw (Exception. underflow))
              (let [tope (peek pila)]
                (cond
                  (> tope 255) (conj (pop pila) 255)
                  (< tope 0) (conj (pop pila) 0)
                  :else pila))))))

(defn op-m [estado]
  (update estado :M (fn [comportamiento]
                      (if (= comportamiento 2)
                        0
                        (inc comportamiento)))))