
export interface Comentario {
  id: number;
  incidenciaId: number;
  autor: string;
  rol: 'Administrador' | 'Agente';
  texto: string;
  fecha: string;
}
