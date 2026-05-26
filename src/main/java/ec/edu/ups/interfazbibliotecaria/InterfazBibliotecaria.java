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
import java.awt.event.*;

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
        ventanaDeInicio1.addWindowListener(new WindowAdapter(){
           @Override
           public void windowClosing(WindowEvent e) {

                System.exit(0);
           }
         });
        
        botonSalir.addActionListener(eventoCerrar -> {
            System.exit(0);
        });
                
        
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
            ventana2.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {

                System.exit(0);
            }
             });
        opcion1.addActionListener(evento2 -> {
             ventana2.setVisible(false);
             Ventana registrarUsuario= new Ventana("Registrar Usuario",650,500);
             registrarUsuario.setLayout(new BorderLayout());
             
             GridLayout datosUsuario = new GridLayout(7,1);
             Panel general = new Panel();
             general.setLayout(datosUsuario);
             
             Panel panelTitulo3 = new Panel();
             Label titulo3 = new Label ("Ingrese los datos");
             panelTitulo3.setLayout(new FlowLayout());
             panelTitulo3.add(titulo3);
            
             Panel panelDatos2 = new Panel();
             Label id = new Label ("Ingrese su nuevo id");
             TextField texto = new TextField(15);
             panelDatos2.add(id);
             panelDatos2.add(texto);
             
             Panel panelDatos3 = new Panel();
             Label datito3 = new Label ("Ingrese el nombre:");
             TextField usu1 = new TextField(15);
             panelDatos3.add(datito3);
             panelDatos3.add(usu1);
             
             Panel panelDatos4 = new Panel();
             Label datito4 = new Label ("Ingrese el apellido:");
             TextField usu4 = new TextField(15);
             panelDatos4.add(datito4);
             panelDatos4.add(usu4);
             
             Panel panelDatos5 = new Panel();
             Label datito5 = new Label ("Ingrese la cedula:");
             TextField usu5 = new TextField(15);
             panelDatos5.add(datito5);
             panelDatos5.add(usu5);
             
             Panel panelDatos6 = new Panel();
             Label datito6 = new Label ("Ingrese la fecha de nacimiento:");
             TextField usu6 = new TextField(15);
             panelDatos6.add(datito6);
             panelDatos6.add(usu6);
             
             Panel panelDatos7 = new Panel();
             Label datito7 = new Label ("Ingrese el correo electronico:");
             TextField usu7 = new TextField(15);
             panelDatos7.add(datito7);
             panelDatos7.add(usu7);
             
             Panel panelBotonDireccion = new Panel();
             Button botonDireccion = new Button("Direccion");
             panelBotonDireccion.add(botonDireccion);
             
             Panel panelBotonRegresar = new Panel();
             Button botonRegresar = new Button("Registrar");
             panelBotonDireccion.add(botonRegresar);
             panelBotonRegresar.add(botonRegresar);
             
             general.add(panelDatos2);
             general.add(panelDatos3);
             general.add(panelDatos4);
             general.add(panelDatos5);
             general.add(panelDatos6);
             general.add(panelDatos7);
             general.add(panelBotonDireccion);
             
             registrarUsuario.add(panelBotonRegresar, BorderLayout.SOUTH);
             registrarUsuario.add(general,BorderLayout.WEST);
             registrarUsuario.add(panelTitulo3,BorderLayout.NORTH );
             registrarUsuario.setLocation(new Point(445,170));
             registrarUsuario.setVisible(true);
             registrarUsuario.addWindowListener(new WindowAdapter(){
             @Override
             public void windowClosing(WindowEvent e) {
                registrarUsuario.setVisible(false);
                ventana2.setVisible(true);
             }
             });
             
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
                 ventanaDireccion.addWindowListener(new WindowAdapter(){
                 @Override
                 public void windowClosing(WindowEvent e) {
                      ventanaDireccion.setVisible(false);
                      registrarUsuario.setVisible(true);
                 }
                });
                 
                 mensaje.addActionListener(eventoR->{
                     ventanaDireccion.setVisible(false);
                     registrarUsuario.setVisible(true);
                 });
             });
            });
        
        opcion2.addActionListener(eventoLibro ->{
            ventana2.setVisible(false);
            Ventana ventanaLibro = new Ventana("Registrar libro",650,500);
            ventanaLibro.setLayout(new BorderLayout());
            Panel principal = new Panel();
            
            Panel tituloL = new Panel();
            Label titleL = new Label("Registrar libro");
            tituloL.setLayout(new FlowLayout());
            tituloL.add(titleL);
            
            Panel ingreseDatos1 = new Panel();
            Label libroT = new Label ("Ingrese el titulo del libro:");
            TextField librito1 = new TextField(15);
            ingreseDatos1.add(libroT);
            ingreseDatos1.add(librito1);
            
            Panel ingreseDatos2 = new Panel();
            Label libroT2 = new Label ("Ingrese el genero del libro:");
            TextField librito2 = new TextField(15);
            ingreseDatos2.add(libroT2);
            ingreseDatos2.add(librito2);
            
            Panel ingreseDatos3 = new Panel();
            Label libroT3 = new Label ("Ingrese el nuevo codigo de libro:");
            TextField librito3 = new TextField(15);
            ingreseDatos3.add(libroT3);
            ingreseDatos3.add(librito3);
            
            Panel ingreseDatos4 = new Panel();
            Label libroT4 = new Label ("Ingrese el numero de paginas:");
            TextField librito4 = new TextField(15);
            ingreseDatos4.add(libroT4);
            ingreseDatos4.add(librito4);
            
            Panel ingreseDatos5 = new Panel();
            Label libroT5 = new Label ("Ingrese la editorial:");
            TextField librito5 = new TextField(15);
            ingreseDatos5.add(libroT5);
            ingreseDatos5.add(librito5);
            
            Panel ingreseDatos6 = new Panel();
            Label libroT6 = new Label ("Ingrese la fecha de publicacion:");
            TextField librito6 = new TextField(15);
            ingreseDatos6.add(libroT6);
            ingreseDatos6.add(librito6);
            
            
            
            Panel salirD = new Panel();
            Button librito8 = new Button("Registrar");
            salirD.add(librito8);
            
            
            GridLayout data2 = new GridLayout(7,1);
            principal.setLayout(data2);
            principal.add(ingreseDatos1);
            principal.add(ingreseDatos2);
            principal.add(ingreseDatos3);
            principal.add(ingreseDatos4);
            principal.add(ingreseDatos5);
            principal.add(ingreseDatos6);
            
           
            ventanaLibro.add(salirD,BorderLayout.SOUTH );
            ventanaLibro.add(tituloL,BorderLayout.NORTH );
            ventanaLibro.add(principal, BorderLayout.WEST);
            ventanaLibro.setLocation(new Point(445,170));
            ventanaLibro.setVisible(true);
            
            ventanaLibro.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                ventanaLibro.setVisible(false);
                ventana2.setVisible(true);
            }
             });
            
            librito8.addActionListener(eventoSa ->{
                ventanaLibro.setVisible(false);
                ventana2.setVisible(true);
            });
            
        });
        
        opcion3.addActionListener(eventoSa ->{
            
           ventana2.setVisible(false);
           Ventana ventanaAutor = new Ventana("Registrar autor",650,500);
           ventanaAutor.setLayout(new BorderLayout());
           Panel principalAutor = new Panel();
           
           Panel tituloA = new Panel();
           Label tAutor = new Label("Registrar autor");
           tituloA.add(tAutor);
           
           
           Panel autor1 = new Panel();
           Label dato1 = new Label("Ingrese el nombre del autor:");
           TextField autorsito1 = new TextField(15);
           autor1.add(dato1);
           autor1.add(autorsito1);
           
           Panel autor2 = new Panel();
           Label dato2 = new Label("Ingrese la nacionalidad del autor:");
           TextField autorsito2 = new TextField(15);
           autor2.add(dato2);
           autor2.add(autorsito2);
           
           Panel autor3 = new Panel();
           Label dato3 = new Label("Ingrese el idioma principal del autor:");
           TextField autorsito3 = new TextField(15);
           autor3.add(dato3);
           autor3.add(autorsito3);
           
           Panel autor4 = new Panel();
           Label dato4 = new Label("Ingrese los premios del autor:");
           TextField autorsito4 = new TextField(15);
           autor4.add(dato4);
           autor4.add(autorsito4);
           
           Panel salirA = new Panel();
           Button libritoA = new Button("Registrar");
           salirA.add(libritoA);
           
           GridLayout data3 = new GridLayout(4,1);
           principalAutor.setLayout(data3);
           principalAutor.add(autor1);
           principalAutor.add(autor2);
           principalAutor.add(autor3);
           principalAutor.add(autor4);
           
           ventanaAutor.add(salirA,BorderLayout.SOUTH);
           ventanaAutor.add(tituloA, BorderLayout.NORTH );
           ventanaAutor.add(principalAutor,BorderLayout.WEST);
           ventanaAutor.setLocation(new Point(445,170));
           ventanaAutor.setVisible(true);
           
           ventanaAutor.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                ventanaAutor.setVisible(false);
                ventana2.setVisible(true);
            }
             });
           
           libritoA.addActionListener(eventoAu ->{
               ventanaAutor.setVisible(false);
               ventana2.setVisible(true);
            
               
           });
         
        });
        
        opcion4.addActionListener(eventoSa ->{
        ventana2.setVisible(false);
        Ventana ventanaPrestamo = new Ventana("Registrar prestamo",650,500);
        ventanaPrestamo.setLayout(new BorderLayout());
        Panel principalPres = new Panel();
        
        Panel tituloPr = new Panel();
        Label tAutor = new Label("Registrar prestamo");
        tituloPr.add(tAutor);
        
        Panel prestamo1 = new Panel();
        Label pres1 = new Label("Ingrese la fecha de inicio:");
        TextField prestamito1 = new TextField(15);
        prestamo1.add(pres1);
        prestamo1.add(prestamito1);
        
        Panel prestamo2 = new Panel();
        Label pres2 = new Label("Ingrese la fecha de devolucion:");
        TextField prestamito2 = new TextField(15);
        prestamo2.add(pres2);
        prestamo2.add(prestamito2);

        Panel prestamo3 = new Panel();
        Label pres3 = new Label("Ingrese los dias de retraso:");
        TextField prestamito3 = new TextField(15);
        prestamo3.add(pres3);
        prestamo3.add(prestamito3);
        
        Panel prestamo4 = new Panel();
        Label pres4 = new Label("Ingrese la multa:");
        TextField prestamito4 = new TextField(15);
        prestamo4.add(pres4);
        prestamo4.add(prestamito4);
        
        Panel prestamo5 = new Panel();
        TextArea listaDeLibros = new TextArea(6,10);
        Button agregarLibro = new Button("Agregar libro");
        prestamo5.add(listaDeLibros);
        prestamo5.add(agregarLibro);
        
        Panel salirP = new Panel();
        Button prestamoR = new Button("Registrar");
        salirP.add(prestamoR);
        
        GridLayout data4 = new GridLayout(5,1);
        principalPres.setLayout(data4);
        principalPres.add(prestamo1);
        principalPres.add(prestamo2);
        principalPres.add(prestamo3);
        principalPres.add(prestamo4);
        principalPres.add(prestamo5);
        
        ventanaPrestamo.add(salirP, BorderLayout.SOUTH);
        ventanaPrestamo.add(tituloPr,BorderLayout.NORTH );
        ventanaPrestamo.add(principalPres,BorderLayout.WEST );
        ventanaPrestamo.setLocation(new Point(445,170));
        ventanaPrestamo.setVisible(true);
        
        ventanaPrestamo.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                ventanaPrestamo.setVisible(false);
                ventana2.setVisible(true);
            }
             });
        prestamoR.addActionListener(eventoPrestamo ->{
            ventanaPrestamo.setVisible(false);
            ventana2.setVisible(true);
           
        });
        
        });
        
        opcion5.addActionListener(eventoInventario ->{
            ventana2.setVisible(false);
            Ventana ventanaInventario = new Ventana("Revisar inventario", 650,500);
            ventanaInventario.setLayout(new BorderLayout());
            Panel principalIn = new Panel();
            
            Panel tituloInve = new Panel();
            Label inve = new Label("Revisar inventario");
            tituloInve.add(inve);
            
            
            Panel librosD = new Panel();
            Label nLibros = new Label("total de libros = 20");
            librosD.add(nLibros);
            
            Panel librosDisponible1 = new Panel();
            Label nLibrosD = new Label("total de libros = 20");
            librosDisponible1.add(nLibrosD);
            
            Panel librosDisponible2 = new Panel();
            Label nLibrosD2 = new Label("total de libros = 20");
            librosDisponible2.add(nLibrosD2);
            
            Panel areaLibros = new Panel();
            Label librito = new Label("libros:");
            TextArea areaDeL = new TextArea(10,30);
            areaLibros.add(areaDeL);
            areaLibros.add(librito);
        
            Panel revisar = new Panel();
            Button listo = new Button("Listo");
            revisar.add(listo);
            
            GridLayout data4 = new GridLayout(5,1);
            principalIn.setLayout(data4);
            principalIn.add(librosD);
            principalIn.add(librosDisponible1);
            principalIn.add(librosDisponible2);
            
            ventanaInventario.add(revisar, BorderLayout.SOUTH);
            ventanaInventario.add(tituloInve,BorderLayout.NORTH );
            ventanaInventario.add(areaLibros,BorderLayout.CENTER);
            ventanaInventario.add(principalIn, BorderLayout.WEST);
            ventanaInventario.setLocation(new Point(445,170));
            ventanaInventario.setVisible(true);
            
            ventanaInventario.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                ventanaInventario.setVisible(false);
                ventana2.setVisible(true);
            }
             });
            
            listo.addActionListener(eventoListo ->{
                ventanaInventario.setVisible(false);
                ventana2.setVisible(true);
                
                
            });
        });
        opcion6.addActionListener(eventoSalirM ->{
            System.exit(0);
        });
        });    
    
}
}
