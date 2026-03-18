(ns animacion-colorida.mv.aritmetica
  (:gen-class)
  (:require [animacion-colorida.mv.pila :refer :all]))

(def division-invalida "Division por cero.")
(def operando-invalido "Operando inválido: ")

(defn obtener-funcion-matematica [codigo]
  (case codigo
    \+ +
    \- -
    \* *
    (throw (Exception. (str operando-invalido codigo)))))

(defn aplicar-operacion-binaria [estado func]
  (let [pila (:pila-datos estado)]
    (if (< (count pila) 2)
      (throw (Exception. underflow))
      (let [operandos (take-last 2 pila)
            resto (vec (drop-last 2 pila))
            resultado (apply func operandos)]
        (assoc estado :pila-datos (conj resto resultado))))))

(defn retornar-condicion-division [estado]
  (cond
    (= (:M estado) 0) (throw (Exception. division-invalida))
    (= (:M estado) 1) [0 0 0]
    :else [255 0 0]))


(defn op-restriccion [estado f]
  (if (< (count (:pila-datos estado)) 2)
    (throw (Exception. underflow))
    (let [{:keys [pila-datos]} estado
          b (peek pila-datos)
          a (peek (pop pila-datos))]
      (if (= b 0)
        (assoc estado :finalizacion-anticipada 1)
        (update estado :pila-datos
                #(conj (pop (pop %)) (f a b))))))); restriccion -> que b no sea 0

(defn op-div [estado]
  (op-restriccion estado quot))

(defn op-mod [estado]
  (op-restriccion estado #(mod (rem %1 %2) (abs %2))))