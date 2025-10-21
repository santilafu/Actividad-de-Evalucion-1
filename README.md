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
