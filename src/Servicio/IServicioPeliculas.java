package Servicio;

import Dominio.Pelicula;

public interface IServicioPeliculas {
    public void ListarPeliculas();
    public void AgregarPeliculas(Pelicula nombre);
    public void BuscarPeliculas(Pelicula nombre);
    public void RegistrarAccion(String accion);
    public void MostrarHistorial();
    public void EliminarPelicula(Pelicula nombre);
}
