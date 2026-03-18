(ns animacion-colorida.maquina-virtual-test
  (:require [clojure.test :refer :all]
            [animacion-colorida.maquina-virtual :refer :all]))

(deftest mv-test
  (testing "Pruebas generales de la máquina virtual\n"

    ;; Casos básicos
    (testing "Comando vacío en píxeles 1 2 3"
      (is (= (calcular-pixel "" 1 2 3) [0 0 0])
          "El comando vacío debería producir el vector [0 0 0]."))

    (testing "Comando X en píxeles 1 2 3"
      (is (= (calcular-pixel "X" 1 2 3) [0 0 1])
          "El comando X debería producir el vector [0 0 1]."))

    (testing "Comando Y en píxeles 1 2 3"
      (is (= (calcular-pixel "Y" 1 2 3) [0 0 2])
          "El comando Y debería producir el vector [0 0 2]."))

    (testing "Comando T en píxeles 1 2 3"
      (is (= (calcular-pixel "T" 1 2 3) [0 0 3])
          "El comando T debería producir el vector [0 0 3]."))

    (testing "Comando XY en píxeles 1 2 3"
      (is (= (calcular-pixel "XY" 1 2 3) [0 1 2])
          "El comando XY debería producir el vector [0 1 2]."))

    (testing "Comando XYT en píxeles 1 2 3"
      (is (= (calcular-pixel "XYT" 1 2 3) [1 2 3])
          "El comando XYT debería producir el vector [1 2 3]."))

    (testing "Comando XYTXYTXY en píxeles 1 2 3"
      (is (= (calcular-pixel "XYTXYTXY" 1 2 3) [3 1 2])
          "El comando XYTXYTXY debería producir el vector [3 1 2]."))

    ;; Comandos numéricos N
    (testing "Comando N1 en píxeles 1 2 3"
      (is (= (calcular-pixel "N1" 1 2 3) [0 0 1])
          "El comando N1 debería producir el vector [0 0 1]."))

    (testing "Comando N2 en píxeles 1 2 3"
      (is (= (calcular-pixel "N2" 1 2 3) [0 0 2])
          "El comando N2 debería producir el vector [0 0 2]."))

    (testing "Comando N3 en píxeles 1 2 3"
      (is (= (calcular-pixel "N3" 1 2 3) [0 0 3])
          "El comando N3 debería producir el vector [0 0 3]."))

    (testing "Comando N4 en píxeles 1 2 3"
      (is (= (calcular-pixel "N4" 1 2 3) [0 0 4])
          "El comando N4 debería producir el vector [0 0 4]."))

    (testing "Comando N5 en píxeles 1 2 3"
      (is (= (calcular-pixel "N5" 1 2 3) [0 0 5])
          "El comando N5 debería producir el vector [0 0 5]."))

    (testing "Comando N6 en píxeles 1 2 3"
      (is (= (calcular-pixel "N6" 1 2 3) [0 0 6])
          "El comando N6 debería producir el vector [0 0 6]."))

    (testing "Comando N7 en píxeles 1 2 3"
      (is (= (calcular-pixel "N7" 1 2 3) [0 0 7])
          "El comando N7 debería producir el vector [0 0 7]."))

    (testing "Comando N8 en píxeles 1 2 3"
      (is (= (calcular-pixel "N8" 1 2 3) [0 0 8])
          "El comando N8 debería producir el vector [0 0 8]."))

    (testing "Comando N9 en píxeles 1 2 3"
      (is (= (calcular-pixel "N9" 1 2 3) [0 0 9])
          "El comando N9 debería producir el vector [0 0 9]."))

    (testing "Comando N8N9 en píxeles 1 2 3"
      (is (= (calcular-pixel "N8N9" 1 2 3) [0 8 9])
          "El comando N8N9 debería producir el vector [0 8 9]."))

    (testing "Comando N7N8N9 en píxeles 1 2 3"
      (is (= (calcular-pixel "N7N8N9" 1 2 3) [7 8 9])
          "El comando N7N8N9 debería producir el vector [7 8 9]."))

    (testing "Comando N0N1N2N3N4N5N6N7 en píxeles 1 2 3"
      (is (= (calcular-pixel "N0N1N2N3N4N5N6N7" 1 2 3) [5 6 7])
          "El comando N0N1N2N3N4N5N6N7 debería producir el vector [5 6 7]."))

    (testing "Comando N4N4N4N4***N1- en píxeles 1 2 3"
      (is (= (calcular-pixel "N4N4N4N4***N1-" 1 2 3) [0 0 255])
          "El comando N4N4N4N4***N1- debería producir el vector [0 0 255]."))

    ;; Comandos de manipulación de pila
    (testing "Comando XYD en píxeles 1 2 3"
      (is (= (calcular-pixel "XYD" 1 2 3) [1 2 2])
          "El comando XYD debería producir el vector [1 2 2]."))

    (testing "Comando N4N5N6D en píxeles 1 2 3"
      (is (= (calcular-pixel "N4N5N6D" 1 2 3) [5 6 6])
          "El comando N4N5N6D debería producir el vector [5 6 6]."))

    (testing "Comando XYP en píxeles 1 2 3"
      (is (= (calcular-pixel "XYP" 1 2 3) [0 0 1])
          "El comando XYP debería producir el vector [0 0 1]."))

    (testing "Comando XYS en píxeles 1 2 3"
      (is (= (calcular-pixel "XYS" 1 2 3) [0 2 1])
          "El comando XYS debería producir el vector [0 2 1]."))

    (testing "Comando XYTS en píxeles 1 2 3"
      (is (= (calcular-pixel "XYTS" 1 2 3) [1 3 2])
          "El comando XYTS debería producir el vector [1 3 2]."))

    (testing "Comando XYTR en píxeles 1 2 3"
      (is (= (calcular-pixel "XYTR" 1 2 3) [2 3 1])
          "El comando XYTR debería producir el vector [2 3 1]."))

    (testing "Comando N9XYTR en píxeles 1 2 3"
      (is (= (calcular-pixel "N9XYTR" 1 2 3) [2 3 1])
          "El comando N9XYTR debería producir el vector [2 3 1]."))

    (testing "Comando N9XYTRP en píxeles 1 2 3"
      (is (= (calcular-pixel "N9XYTRP" 1 2 3) [9 2 3])
          "El comando N9XYTRP debería producir el vector [9 2 3]."))

    ;; Operaciones aritméticas
    (testing "Comando XY+ en píxeles 1 2 3"
      (is (= (calcular-pixel "XY+" 1 2 3) [0 0 3])
          "El comando XY+ debería producir el vector [0 0 3]."))

    (testing "Comando N1N1+ en píxeles 1 2 3"
      (is (= (calcular-pixel "N1N1+" 1 2 3) [0 0 2])
          "El comando N1N1+ debería producir el vector [0 0 2]."))

    (testing "Comando XYT++ en píxeles 1 2 3"
      (is (= (calcular-pixel "XYT++" 1 2 3) [0 0 6])
          "El comando XYT++ debería producir el vector [0 0 6]."))

    (testing "Comando XY+ en píxeles 2147483637 10 3"
      (is (thrown? Exception (calcular-pixel "XY+" 2147483637 10 3))
          "El comando XY+ con valores grandes debería producir error R G B no válido"))

    (testing "Comando XY- en píxeles 1 2 3"
      (is (thrown? Exception(calcular-pixel "XY-" 1 2 3))
          "El comando XY- debería producir error R G B no válido."))

    (testing "Comando XY* en píxeles 3 2 1"
      (is (= (calcular-pixel "XY*" 3 2 1) [0 0 6])
          "El comando XY* debería producir el vector [0 0 6]."))

    (testing "Comando XY* en píxeles -3 2 1"
      (is (thrown? Exception (calcular-pixel "XY*" -3 2 1))
          "El comando XY* con x negativo debería producir error R G B no válido."))

    (testing "Comando XY* en píxeles 3 -2 1"
      (is (thrown? Exception (calcular-pixel "XY*" 3 -2 1))
          "El comando XY* con y negativo debería producir error R G B no válido."))

    (testing "Comando XY* en píxeles -3 -2 1"
      (is (= (calcular-pixel "XY*" -3 -2 1) [0 0 6])
          "El comando XY* con ambos negativos debería producir el vector [0 0 6]."))

    (testing "Comando XY/ en píxeles 4 2 1"
      (is (= (calcular-pixel "XY/" 4 2 1) [0 0 2])
          "El comando XY/ debería producir el vector [0 0 2]."))

    (testing "Comando XY/ en píxeles 4 3 1"
      (is (= (calcular-pixel "XY/" 4 3 1) [0 0 1])
          "El comando XY/ debería producir el vector [0 0 1]."))

    (testing "Comando XY/ en píxeles -4 3 1"
      (is (thrown? Exception (calcular-pixel "XY/" -4 3 1))
          "El comando XY/ con x negativo debería producir error R G B no válido."))

    (testing "Comando XY/ en píxeles 4 -3 1"
      (is (thrown? Exception (calcular-pixel "XY/" 4 -3 1))
          "El comando XY/ con y negativo debería producir error R G B no válido."))

    (testing "Comando XY/ en píxeles 4 5 1"
      (is (= (calcular-pixel "XY/" 4 5 1) [0 0 0])
          "El comando XY/ debería producir el vector [0 0 0]."))

    (testing "Comando XY% en píxeles 4 5 1"
      (is (= (calcular-pixel "XY%" 4 5 1) [0 0 4])
          "El comando XY% debería producir el vector [0 0 4]."))

    (testing "Comando XY% en píxeles 7 5 1"
      (is (= (calcular-pixel "XY%" 7 5 1) [0 0 2])
          "El comando XY% debería producir el vector [0 0 2]."))

    (testing "Comando XY% en píxeles 7 -5 1"
      (is (= (calcular-pixel "XY%" 7 -5 1) [0 0 2])
          "El comando XY% con y negativo debería producir el vector [0 0 2]."))

    (testing "Comando XY% en píxeles -7 5 1"
      (is (= (calcular-pixel "XY%" -7 5 1) [0 0 3])
          "El comando XY% con x negativo debería producir el vector [0 0 3]."))

    (testing "Comando XY% en píxeles -7 -5 1"
      (is (= (calcular-pixel "XY%" -7 -5 1) [0 0 3])
          "El comando XY% con ambos negativos debería producir el vector [0 0 3]."))

    ;; Operaciones lógicas
    (testing "Comando XY^ en píxeles 1 3 2"
      (is (= (calcular-pixel "XY^" 1 3 2) [0 0 2])
          "El comando XY^ debería producir el vector [0 0 2]."))

    (testing "Comando XY& en píxeles 1 3 2"
      (is (= (calcular-pixel "XY&" 1 3 2) [0 0 1])
          "El comando XY& debería producir el vector [0 0 1]."))

    (testing "Comando XY| en píxeles 1 3 2"
      (is (= (calcular-pixel "XY|" 1 3 2) [0 0 3])
          "El comando XY| debería producir el vector [0 0 3]."))

    (testing "Comando X! en píxeles 0 2 3"
      (is (= (calcular-pixel "X!" 0 2 3) [0 0 1])
          "El comando X! con x=0 debería producir el vector [0 0 1]."))

    (testing "Comando X! en píxeles 1 2 3"
      (is (= (calcular-pixel "X!" 1 2 3) [0 0 0])
          "El comando X! con x=1 debería producir el vector [0 0 0]."))

    (testing "Comando Y! en píxeles 1 2 3"
      (is (= (calcular-pixel "Y!" 1 2 3) [0 0 0])
          "El comando Y! debería producir el vector [0 0 0]."))

    (testing "Comando T! en píxeles 1 2 3"
      (is (= (calcular-pixel "T!" 1 2 3) [0 0 0])
          "El comando T! debería producir el vector [0 0 0]."))

    (testing "Comando X! en píxeles -1 2 3"
      (is (= (calcular-pixel "X!" -1 2 3) [0 0 0])
          "El comando X! con x=-1 debería producir el vector [0 0 0]."))

    (testing "Comando X! en píxeles -2 2 3"
      (is (= (calcular-pixel "X!" -2 2 3) [0 0 0])
          "El comando X! con x=-2 debería producir el vector [0 0 0]."))

    (testing "Comando X!! en píxeles 2 2 3"
      (is (= (calcular-pixel "X!!" 2 2 3) [0 0 1])
          "El comando X!! debería producir el vector [0 0 1]."))

    ;; Operaciones de comparación
    (testing "Comando XY= en píxeles 1 2 3"
      (is (= (calcular-pixel "XY=" 1 2 3) [0 0 0])
          "El comando XY= debería producir el vector [0 0 0]."))

    (testing "Comando XX= en píxeles 1 2 3"
      (is (= (calcular-pixel "XX=" 1 2 3) [0 0 1])
          "El comando XX= debería producir el vector [0 0 1]."))

    (testing "Comando XY< en píxeles 1 2 3"
      (is (= (calcular-pixel "XY<" 1 2 3) [0 0 1])
          "El comando XY< debería producir el vector [0 0 1]."))

    (testing "Comando XY> en píxeles 1 2 3"
      (is (= (calcular-pixel "XY>" 1 2 3) [0 0 0])
          "El comando XY> debería producir el vector [0 0 0]."))

    ;; Bucles
    (testing "Comando XN0[N1+] en píxeles 1 2 3"
      (is (= (calcular-pixel "XN0[N1+]" 1 2 3) [0 0 1])
          "El comando XN0[N1+] debería producir el vector [0 0 1]."))

    (testing "Comando XN0N1-[N1+] en píxeles 1 2 3"
      (is (= (calcular-pixel "XN0N1-[N1+]" 1 2 3) [0 0 1])
          "El comando XN0N1-[N1+] debería producir el vector [0 0 1]."))

    (testing "Comando XN1[N1+] en píxeles 1 2 3"
      (is (= (calcular-pixel "XN1[N1+]" 1 2 3) [0 0 2])
          "El comando XN1[N1+] debería producir el vector [0 0 2]."))

    (testing "Comando N2N3[N4+] en píxeles 1 2 3"
      (is (= (calcular-pixel "N2N3[N4+]" 1 2 3) [0 0 14])
          "El comando N2N3[N4+] debería producir el vector [0 0 14]."))

    (testing "Comando XTX-[N9+] en píxeles 1 2 3"
      (is (= (calcular-pixel "XTX-[N9+]" 1 2 3) [0 0 19])
          "El comando XTX-[N9+] debería producir el vector [0 0 19]."))

    (testing "Comando XTX-[N9+]X en píxeles 1 2 3"
      (is (= (calcular-pixel "XTX-[N9+]X" 1 2 3) [0 19 1])
          "El comando XTX-[N9+]X debería producir el vector [0 19 1]."))

    (testing "Comando XX-[N4+] en píxeles 1 2 3"
      (is (= (calcular-pixel "XX-[N4+]" 1 2 3) [0 0 0])
          "El comando XX-[N4+] debería producir el vector [0 0 0]."))

    (testing "Comando XX-[N4+]X en píxeles 1 2 3"
      (is (= (calcular-pixel "XX-[N4+]X" 1 2 3) [0 0 1])
          "El comando XX-[N4+]X debería producir el vector [0 0 1]."))

    (testing "Comando N0N2[N3[N1+]] en píxeles 1 2 3"
      (is (= (calcular-pixel "N0N2[N3[N1+]]" 1 2 3) [0 0 6])
          "El comando N0N2[N3[N1+]] debería producir el vector [0 0 6]."))

    (testing "Comando N0N2[N3[N4[N1+]]] en píxeles 1 2 3"
      (is (= (calcular-pixel "N0N2[N3[N4[N1+]]]" 1 2 3) [0 0 24])
          "El comando N0N2[N3[N4[N1+]]] debería producir el vector [0 0 24]."))

    ;; Casos de error
    (testing "Comando XYTXYTXYT en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "XYTXYTXYT" 1 2 3))
          "El comando XYTXYTXYT debería generar un error."))

    (testing "Comando NNNNNNNNN en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "NNNNNNNNN" 1 2 3))
          "El comando NNNNNNNNN debería generar un error."))

    (testing "Comando N0N1N2N3N4N5N6N7N8 en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "N0N1N2N3N4N5N6N7N8" 1 2 3))
          "El comando N0N1N2N3N4N5N6N7N8 debería generar un error."))

    (testing "Comando N0N1N2N3N4N5N6N7ND en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "N0N1N2N3N4N5N6N7ND" 1 2 3))
          "El comando N0N1N2N3N4N5N6N7ND debería generar un error."))

    (testing "Comando P en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "P" 1 2 3))
          "El comando P debería generar un error."))

    (testing "Comando XYR en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "XYR" 1 2 3))
          "El comando XYR debería generar un error."))

    (testing "Comando XS en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "XS" 1 2 3))
          "El comando XS debería generar un error."))

    (testing "Comando X+ en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "X+" 1 2 3))
          "El comando X+ debería generar un error."))

    (testing "Comando TX-[N1+] en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "TX-[N1+]" 1 2 3))
          "El comando TX-[N1+] debería generar un error."))

    (testing "Comando N0N1[N1[N1[N1[N1[N1[N1[N1[N1[N1+]]]]]]]]] en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "N0N1[N1[N1[N1[N1[N1[N1[N1[N1[N1+]]]]]]]]]" 1 2 3))
          "El comando con 10 niveles de anidamiento debería generar un error."))

    (testing "Comando XYT+++ en píxeles 1 2 3 debería generar error"
      (is (thrown? Exception (calcular-pixel "XYT+++" 1 2 3))
          "El comando XYT+++ debería generar un error."))

    (testing "Comando XY+ en píxeles 2147483637 11 3 debería generar error por overflow"
      (is (thrown? Exception (calcular-pixel "XY+" 2147483637 11 3))
          "El comando XY+ con overflow debería generar un error."))

    (testing "Comando XY- en píxeles -2147483638 11 3 debería generar error por underflow"
      (is (thrown? Exception (calcular-pixel "XY-" -2147483638 11 3))
          "El comando XY- con underflow debería generar un error."))

    (testing "Comando XY* en píxeles 1073741823 4 3 debería generar error por overflow"
      (is (thrown? Exception (calcular-pixel "XY*" 1073741823 4 3))
          "El comando XY* con overflow debería generar un error."))

    (testing "Comando XY* en píxeles -1073741823 -4 3 debería generar error por overflow"
      (is (thrown? Exception (calcular-pixel "XY*" -1073741823 -4 3))
          "El comando XY* con overflow (negativos) debería generar un error."))

    (testing "Comando XY* en píxeles -1073741824 4 3 debería generar error por overflow"
      (is (thrown? Exception (calcular-pixel "XY*" -1073741824 4 3))
          "El comando XY* con overflow debería generar un error."))

    (testing "Comando XY* en píxeles 1073741824 -4 3 debería generar error por overflow"
      (is (thrown? Exception (calcular-pixel "XY*" 1073741824 -4 3))
          "El comando XY* con overflow debería generar un error."))

    (testing "Comando XY/ en píxeles 1 0 3 debería generar error por división entre cero"
      (is (thrown? Exception (calcular-pixel "XY/" 1 0 3))
          "El comando XY/ con división entre cero debería generar un error."))

    (testing "Comando XY% en píxeles 1 0 3 debería generar error por módulo con cero"
      (is (thrown? Exception (calcular-pixel "XY%" 1 0 3))
          "El comando XY% con módulo entre cero debería generar un error."))))