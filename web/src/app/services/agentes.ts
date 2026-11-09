
import { Injectable } from '@angular/core';
import { Agente } from '../models/agente';

// Decorador que permite que Angular gestione este servicio
// y lo comparta en toda la aplicación.
@Injectable({
  providedIn: 'root'
})
export class AgentesService {

  // Lista privada de agentes de prueba.
  // Estos datos se almacenan en memoria y se perderán al reiniciar la aplicación.
  private agentes: Agente[] = [
    {
      id: 1,
      nombre: 'Carlos García',
      email: 'carlos@incidencias.es',
      especialidad: 'Alumbrado',
      activo: true
    },
    {
      id: 2,
      nombre: 'Laura Martínez',
      email: 'laura@incidencias.es',
      especialidad: 'Limpieza',
      activo: true
    },
    {
      id: 3,
      nombre: 'Javier López',
      email: 'javier@incidencias.es',
      especialidad: 'Vía pública',
      activo: true
    }
  ];

  // Devuelve la lista completa de agentes, estén activos o no.
  obtenerTodos(): Agente[] {
    return this.agentes;
  }

  // Devuelve únicamente los agentes cuyo campo "activo" sea true.
  // filter() crea un nuevo array con los elementos que cumplen la condición.
  obtenerActivos(): Agente[] {
    return this.agentes.filter(agente => agente.activo);
  }
}
