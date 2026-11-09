
export interface Actividad {
  id: number;
  incidenciaId: number;
  tipo:
    | 'Creacion'
    | 'Cambio de estado'
    | 'Cambio de prioridad'
    | 'Asignacion'
    | 'Comentario'
    | 'Resolucion';
  descripcion: string;
  autor: string;
  rol: 'Administrador' | 'Agente' | 'Ciudadano';
  fecha: string;
}
