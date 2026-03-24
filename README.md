# Parcial segundo corte Samuel Leonardo Albarracin Vergara
## enunciado de la formula matematica a resolver: 

Números de Catalan
Sus servicios matemáticos deben incluir una función.

Una para calcular los números de Catalan desde C0​ hasta Cn​: catalan(n) retorna un JSON con la lista C0​,…,Cn​. (Recibe solo enteros no negativos).

Definición

![](img/formulacatalan.png)

Implementación requerida
Implemente programación dinámica con la recurrencia anterior, calculando cada Cn​ a partir de los previos. Use aritmética de enteros (en Java, BigInteger si es necesario). No use funciones de librerías que ya entreguen Catalan o combinatorias cerradas.

Detalles adicionales de la arquitectura y del API
Implemente el servicio para responder al método HTTP GET. Use el nombre de la función especificado y pase el parámetro en la variable de query con nombre "value".

Ejemplo de llamado (EC2)

https://amazonxxx.x.xxx.x.xxx:{port}/catalan?value=10

Salida (JSON)

{
  "operation": "Secuencia de Catalan",
  "input": 10,
  "output": "1, 1, 2, 5, 14, 42, 132, 429, 1430, 4862, 16796"
}

## Solución propuesta: 
Como primer paso cree un proyecto maven vacio, con carpetas como main (en donde irán las clases), resources (en donde irá el HTML, o lo visual de mi proyecto), y los test.
Se crea como se pide un proxyservice y un controller para el proxy, y el mathapplication que es en donde se encuentra la función de catalan

Ya se tienen creadas las instancias de EC2 en amazon aws academy:

![](img/instanciascreadas.png)



## pruebas de que ya está corriendo: 
- En local: 
![](img/corriendo en local)

- Subiendo a las instancias EC2:
![](img/instanciacorriendo.png)