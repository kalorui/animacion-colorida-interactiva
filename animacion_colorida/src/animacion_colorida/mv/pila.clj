(ns animacion-colorida.mv.pila
  (:gen-class))

(def underflow "Stack underflow.")
(def overflow "Stack overflow.")

(defn apilar [estado dato]
  (let [cant-pila (count (:pila-datos estado))]
    (if (>= cant-pila 8)
      (throw (Exception. overflow))
      (update estado :pila-datos conj dato))))

(defn desapilar [estado]
  (let [cant-pila (count (:pila-datos estado))]
    (if (<= cant-pila 0)
      (throw (Exception. underflow))
      (update estado :pila-datos pop))))

(defn ver-tope [estado]
  (if (<= (count (:pila-datos estado)) 0)
    (throw (Exception. underflow))
    (peek (:pila-datos estado))))

(defn operar-n-ultimos [pila funcion n]
  (let [ultimos (take-last n pila)
        resto (drop-last n pila)
        resultado (funcion (vec ultimos))]
    (vec (concat resto resultado))))

(defn intercambiar-dos-ultimos [estado]
  (if (< (count (:pila-datos estado)) 2)
    (throw (Exception. underflow))
    (assoc estado :pila-datos (operar-n-ultimos (:pila-datos estado) reverse 2))))

(defn desplazar-vector [vector]
  (let [primero (first vector)]
    (conj (vec (rest vector)) primero)))

(defn rotar-tres-ultimos [estado]
  (if (< (count (:pila-datos estado)) 3)
    (throw (Exception. underflow))
    (assoc estado :pila-datos (operar-n-ultimos (:pila-datos estado) desplazar-vector 3))))