/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.interfazbibliotecaria;
import ec.edu.ups.interfazbibliotecaria.ventanas.Ventana;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.Point;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.ActionListener;
/**
 *
 * @author Miguel Maza
 */
public class InterfazBibliotecaria {

    public static void main(String[] args) {
        Ventana ventanaDeInicio1 = new Ventana("Inicio",530,430);
        ventanaDeInicio1.setLayout(new BorderLayout());
        
        Panel panelTitulo = new Panel();
        Label titulo = new Label("Sistema bibliotecario", Label.CENTER);
        panelTitulo.add(titulo);
        
        Label opcion = new Label("Ingrese su id :");
        TextField caja = new TextField(15);
        Panel panelDatos = new Panel();
        panelDatos.setLayout(new FlowLayout(FlowLayout.CENTER,20,80));
        panelDatos.add(opcion);
        panelDatos.add(caja);
   
        Panel panelBoton = new Panel();
        Button botonSalir = new Button ("Salir");
        Button botonIngresar = new Button ("Ingresar");
        panelBoton.setLayout(new FlowLayout());
        panelBoton.add(botonSalir);
        panelBoton.add(botonIngresar);
        
        
       
        ventanaDeInicio1.add(panelDatos,BorderLayout.CENTER );
        ventanaDeInicio1.add(panelTitulo,BorderLayout.NORTH );
        ventanaDeInicio1.add(panelBoton ,BorderLayout.SOUTH);
        ventanaDeInicio1.setLocation(new Point(510,200));
        ventanaDeInicio1.setVisible(true);
        
        
        botonIngresar.addActionListener(evento1 -> {
            ventanaDeInicio1.setVisible(false);
            Ventana ventana2 = new Ventana("Menu",650,500);
            ventana2.setLayout(new BorderLayout() );
            
            Panel panelTitulo2 = new Panel ();
            Label tituloMenu = new Label("Registro");
            panelTitulo2.setLayout(new FlowLayout());
            panelTitulo2.add(tituloMenu);
            
            Panel panelOpciones = new Panel();
            Button opcion1 = new Button ("Registro de usuarios");
            Button opcion2 = new Button ("Registro de libros");
            Button opcion3 = new Button ("Registro de autor");
            Button opcion4 = new Button ("Registro de prestamo");
            Button opcion5 = new Button ("Revision de inventario");
            Button opcion6 = new Button ("Salir");
            GridLayout menus = new GridLayout(3,3);
            panelOpciones.setLayout(menus);
            panelOpciones.add(opcion1);
            panelOpciones.add(opcion2);
            panelOpciones.add(opcion3);
            panelOpciones.add(opcion4);
            panelOpciones.add(opcion5);
            panelOpciones.add(opcion6);
            
            ventana2.add(panelOpciones);
            ventana2.add(panelTitulo2,BorderLayout.NORTH );
            ventana2.setLocation(new Point(445,170));
            ventana2.setVisible(true);
        opcion1.addActionListener(evento2 -> {
             ventana2.setVisible(false);
             Ventana registrarUsuario= new Ventana("Registrar Usuario",650,500);
             registrarUsuario.setLayout(new BorderLayout());
             
             GridLayout datosUsuario = new GridLayout(3,1);
             Panel general = new Panel();
             general.setLayout(datosUsuario);
             
             Panel panelTitulo3 = new Panel();
             Label titulo3 = new Label ("Ingrese los datos");
             panelTitulo3.setLayout(new FlowLayout());
             panelTitulo3.add(titulo3);
            
             Panel panelDatos2 = new Panel();
             Label id = new Label ("Ingrese su nuevo id");
             
             TextField texto = new TextField(15);
             //panelDatos2.setLayout(new FlowLayout());
             panelDatos2.add(id);
             panelDatos2.add(texto);
             
             Panel panelBotonDireccion = new Panel();
             Button botonDireccion = new Button("Direccion");
             panelBotonDireccion.add(botonDireccion);
             
             Panel panelBotonRegresar = new Panel();
             Button botonRegresar = new Button("Registrar");
             panelBotonDireccion.add(botonRegresar);
             panelBotonRegresar.add(botonRegresar);
             
             general.add(panelDatos2);
             general.add(panelBotonDireccion);
             general.add(panelBotonRegresar);
             registrarUsuario.add(general);
             registrarUsuario.add(panelTitulo3,BorderLayout.NORTH );
             registrarUsuario.setLocation(new Point(445,170));
             registrarUsuario.setVisible(true);
             
             botonRegresar.addActionListener(eventoRe ->{
                 registrarUsuario.setVisible(false);
                 ventana2.setVisible(true);
             });
            
             botonDireccion.addActionListener(eventoD ->{
                 registrarUsuario.setVisible(false);
                 Ventana ventanaDireccion = new Ventana("Direccion",650,500);
                 ventanaDireccion.setLayout(new BorderLayout());
                 Panel panelP = new Panel();
                 
                 Panel tituloU = new Panel(new FlowLayout());
                 Label registrp = new Label("Registro");
                 tituloU.add(registrp);
               
                 
                 Panel datosC = new Panel(new FlowLayout(FlowLayout.LEFT));
                 Label ciudad = new Label("Ingrese la ciudad:");
                 TextField textoC = new TextField(15);
                 datosC.add(ciudad);
                 datosC.add(textoC);
                 
                 Panel datosP = new Panel(new FlowLayout(FlowLayout.LEFT));
                 Label parroquia = new Label("Ingrese la parroquia:");
                 TextField textoP = new TextField(15);
                 datosP.add(parroquia);
                 datosP.add(textoP);
                 
                 Panel datosCP = new Panel(new FlowLayout(FlowLayout.LEFT));
                 Label callePrincipal = new Label("Ingrese la calle principal:");
                 TextField textoC2 = new TextField(15);
                 datosCP.add(callePrincipal);
                 datosCP.add(textoC2);
                 
                 Panel datosCod = new Panel(new FlowLayout(FlowLayout.LEFT));
                 Label codigoPostal = new Label("Codigo postal:");
                 TextField textoCod = new TextField(15);
                 datosCod.add(codigoPostal);
                 datosCod.add(textoCod);
                 
                 Panel listo = new Panel(new FlowLayout());
                 Button mensaje = new Button("Registrar");
                 listo.add(mensaje);
                 
                 
                 GridLayout data = new GridLayout(4,1);
                 panelP.setLayout(data);
                 panelP.add(datosC);
                 panelP.add(datosP);
                 panelP.add(datosCP);
                 panelP.add(datosCod);
                 
                 ventanaDireccion.add(panelP);
                 ventanaDireccion.add(tituloU, BorderLayout.NORTH);
                 ventanaDireccion.add(listo, BorderLayout.SOUTH);
                 ventanaDireccion.setLocation(new Point(445,170));
                 ventanaDireccion.setVisible(true);
                 
                 mensaje.addActionListener(eventoR->{
                     ventanaDireccion.setVisible(false);
                     registrarUsuario.setVisible(true);
                 });
             });
            });
        
        opcion2.addActionListener(eventoLibro ->{
            ventana2.setVisible(false);
            Ventana ventanaLibro = new Ventana("Registrar libro",650,500);
            ventanaLibro.setLocation(new Point(445,170));
            ventanaLibro.setVisible(true);
            
        });
        
        });
        
        
        
    }
}
