# 🧠 Unidad 1 – Programación Multiproceso
## 💻 Actividad: “Bases de datos MACANICA”

### 🎯 Objetivo
Adquirir soltura en el desarrollo de aplicaciones **multiproceso** mediante la creación y ejecución de varios procesos Java concurrentes.

---

## 📄 1. ¿Qué es la programación concurrente?

La **programación concurrente** permite ejecutar varios procesos o hilos al mismo tiempo.  
Cada proceso puede realizar una tarea diferente, compartiendo o no recursos del sistema.  
El objetivo es mejorar el rendimiento y la eficiencia aprovechando el tiempo de la CPU.

**Ejemplo:**  
Mientras un proceso calcula operaciones pesadas, otro puede gestionar la interfaz o leer datos sin que el programa se bloquee.

---

## ⚙️ 2. Tipos de programación concurrente

| Tipo | Descripción | Ventajas | Inconvenientes |
|------|--------------|-----------|----------------|
| **Multitarea** | Varios procesos independientes se ejecutan en el sistema operativo. | Mayor aprovechamiento de CPU. Separación de tareas. | Consumo de memoria alto. Difícil sincronización. |
| **Multihilo** | Un solo proceso con varios hilos que comparten memoria. | Comunicación más rápida. Menor consumo. | Si un hilo falla, puede afectar a todo el proceso. |
| **Paralela** | Tareas simultáneas en distintos núcleos o procesadores. | Gran rendimiento en cálculos intensivos. | Requiere hardware preparado y sincronización compleja. |
| **Distribuida** | Ejecución en distintos equipos conectados en red. | Escalabilidad. Reparto de carga. | Dependencia de red. Mayor complejidad técnica. |

---
## 🛠 3. Prueba en CMD
Ejecución del programa desde la consola de Windows:
![img.png](img.png)

## 📚 4. Ejecutar el codigo comprobando en el administrador de tareas
Visualización del proceso en el Administrador de tareas:
![img_1.png](img_1.png)

## 📂 5. Preguntas

**¿Qué estás haciendo con la sentencia Thread.sleep(10000)?**

Con esa sentencia estoy pausando la ejecución del programa durante 10 000 milisegundos (10 segundos).
El hilo actual se “duerme” ese tiempo, lo que significa que el programa no continúa ejecutando instrucciones hasta que pasa ese intervalo.
Sirve para simular retardos o dar tiempo a otros procesos o hilos a ejecutarse.

---

**¿Qué representa la clase Thread?**

La clase Thread representa un hilo de ejecución, es decir, una unidad independiente de trabajo dentro de un proceso.
Permite crear y controlar tareas que se ejecutan de forma concurrente, como pausar, iniciar o detener la ejecución de un bloque de código sin afectar al resto del programa.

---

**¿Qué relación existe entre los hilos y los procesos?**

Un proceso es un programa en ejecución que tiene su propio espacio de memoria y recursos del sistema.
Los hilos son “subprocesos” dentro de un proceso: comparten la misma memoria y recursos, pero pueden ejecutarse de manera simultánea.
En resumen, un proceso puede contener varios hilos que trabajan en paralelo dentro del mismo programa.

**👨‍💻 Autor:** Santiago Lafuente Hernández  
**📆 Fecha:** 21/10/2025
