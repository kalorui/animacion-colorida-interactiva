(ns animacion-colorida.mv.logica
  (:gen-class)
  (:require [animacion-colorida.mv.pila :refer :all])
  (:require [animacion-colorida.mv.aritmetica :refer [operando-invalido]]))

(defn obtener-funcion-bits [codigo]
  (case codigo
    \^ bit-xor
    \& bit-and
    \| bit-or
    (throw (Exception. (str operando-invalido codigo)))))

(defn obtener-binario [a b func] ;para funciones como = > <
  (if (func a b)
    1
    0))

(defn obtener-funcion-logica [codigo]
  (case codigo
    \= #(obtener-binario %1 %2 =)
    \> #(obtener-binario %1 %2 >)
    \< #(obtener-binario %1 %2 <)
    (throw (Exception. (str operando-invalido codigo)))))

(defn op-exclamacion [estado]
  (let [tope (peek (:pila-datos estado)) estado-actualizado (desapilar estado)] ;TODO: lanzar error si hay menos de 1 dato en la pila
    (if (= 0 tope)
      (apilar estado-actualizado 1)
      (apilar estado-actualizado 0))))