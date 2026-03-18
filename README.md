# TP2: Animación colorida

Proyecto académico desarrollado como parte de la materia **Paradigmas de Programación** en la **Facultad de Ingeniería de la Universidad de Buenos Aires (FIUBA)**.

---

## 📌 Información del proyecto

- **Nombre del grupo:** Grupo Funcional
- **Integrantes:**
    - Carlos Ruiz
    - Lorenzo Puchetta
- **Materia:** Paradigmas de Programación
- **Universidad:** Facultad de Ingeniería - Universidad de Buenos Aires (FIUBA)
- **Docentes:** Diego Essaya, Santiago Maraggi
- **Corrector:** Lihuén Carranza
- **Lenguaje principal:** Clojure

---

## 🎮 Descripción

**TP2: Animación colorida** es un programa que genera una animación en 256 cuadros
de 256x256 pixeles, donde el valor de cada píxel se debe calcular usando funciones
puras en una máquina virtual que recibe el código a ejecutar, las coordenadas del
píxel y el tiempo t y devuelve el color del píxel R, G B (0-255).

Se evaluarán los siguientes conceptos:

- Programación funcional (el programa debe ser escrito en lenguaje Clojure)
- Programación orientada a eventos
- Interfaces gráficas
- Concurrencia

---

## ⚙️ Instalación y ejecución

- REQUISITOS:
    - Java JDK 24.0 o superior
    - Leiningen 2.0 o superior
- Clonar el repositorio
- Acceder a la carpeta animacion-colorida
- Ejecutar el comando `lein run` o `lein run <comando>`

## 🎮 Comandos
A continuación el listado de comandos que puede ejecutar la máquina virtual.

Si el código contiene un caracter que no es un comando válido, se produce un error.

**X**

- Apila en DS el valor de la coordenada x.

**Y**

- Apila en DS el valor de la coordenada y.

**T**

- Apila en DS el valor de la coordenada t.

**N**

- Apila en DS el valor 0.

**0 - 9**

- Multiplica el valor en el tope de DS por 10, y le suma el valor del dígito decimal.

Por ejemplo, N126:

    N Apila 0.
    1 Queda 0 * 10 + 1 = 1
    2 Queda 1 * 10 + 2 = 12
    6 Queda 12 * 10 + 6 = 126

- El siguiente código, entonces, genera una imagen de un color pleno violeta pastel: N146N111N218

**C**

- Clamp: Si el valor en el tope de DS es negativo, se reemplaza por 0. Si es mayor a 255, se reemplaza por 255.
- Por ejemplo, el código XY+ produce un error cuando el valor es mayor a 255, mientras que XY+C no.

**D**

- Apila el valor que está en el tope de DS.

**P**

- Desapila un valor de DS y lo descarta.

**S**

- Intercambia los 2 valores en el tope de DS.

**R**

- Rota los 3 valores en el tope de DS. [... a b c] -> [... b c a]

**!**

- Se desapila un valor a de DS. Si a es 0, se apila 1. En caso contrario se apila 0.

**+**

- Desapila b. Desapila a. Apila a + b.

- Por ejemplo, el código N70N50+ deja 120 en DS.

**-**

- Desapila b. Desapila a. Apila a - b.

**"*"**

- Desapila b. Desapila a. Apila a * b.

**^**

- Desapila b. Desapila a. Apila a ^ b. (operación de bits XOR).

**&**

- Desapila b. Desapila a. Apila a & b. (operación de bits AND).

**|**

- Desapila b. Desapila a. Apila a | b. (operación de bits OR).

**=**

- Desapila 2 valores. Apila 1 si son iguales, 0 en caso contrario.

- Por ejemplo, el código XY=N255* muestra una línea diagonal azul. El código XY=!N255* muestra una línea diagonal negra sobre un fondo azul.

**<**

- Desapila b. Desapila a. Apila 1 si a < b, 0 en caso contrario.

**>**

- Desapila b. Desapila a. Apila 1 si a > b, 0 en caso contrario.

**/**

- Desapila b. Desapila a.

- Si b es 0:

    Si el modo M es 0, la ejecución de la máquina virtual finaliza con un error.
    Si el modo M es 1, se ignora el error y la ejecución de la máquina virtual finaliza con el valor del pixel RGB = 0, 0, 0.
    Si el modo M es 2, se ignora el error y la ejecución de la máquina virtual finaliza con el valor del pixel RGB = 255, 0, 0.

- En caso contrario, apila a / b (división entera).

**%**

- Desapila b. Desapila a.

- Si b es 0: mismo comportamiento que /.

- En caso contrario, apila a % b (resto de la división entera).

- Nota: Hay diferentes variantes de la operación “modulo” cuando los operandos son negativos. En este caso se busca el modulo según la división euclídea.

- Por ejemplo, el código NN8-N5% deja 2 en DS.

**M**

- Incrementa el valor de M. Si es 2 pasa a ser 0.

Por ejemplo:

    El código XY% produce un error.
    El código MXY% produce una imagen en la que algunos pixeles son negros indicando el error.
    El código MMXY% produce una imagen en la que algunos pixeles son rojos indicando el error.

**[**

- Marca el inicio de un ciclo.

- Desapila un valor a de DS, que se usará como contador.

- Si a es positivo, se apila en LS los valores de IDX + 1 y a. Luego se incrementa IDX y comienza la ejecución del ciclo.

- En caso contrario, se saltea la ejecución del ciclo. En este caso se busca el ] correspondiente en el código (teniendo en cuenta los [] anidados), y se reemplaza el valor de IDX por la posición del ].

**]**

- Marca el fin de un ciclo.

- Se decrementa el contador en el tope de LS.

- Si el contador es positivo, se debe iterar una vez más. Se reemplaza IDX por el valor en el tope de LS.

- En caso contrario, se desapila de LS y se incrementa IDX continuando la ejecución en el siguiente comando luego de ].

