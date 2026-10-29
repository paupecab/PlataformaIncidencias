/* This file defines the Agente interface, which represents an agent in the system.
Each agent has an id, name, email, specialty, and an active status.
Mas adelante habrá que añadirle un array de incidencias asignadas, pero de momento no es necesario.
queda pendiente ver la opcion de visualizar una agenda de cada uno de los agentes para asignar incidencias a los agentes 
 de manera más eficiente.*/

export interface Agente {
  id: number;
  nombre: string;
  email: string;
  especialidad: string;
  activo: boolean;
}
