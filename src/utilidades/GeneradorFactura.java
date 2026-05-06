package utilidades;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class GeneradorFactura {

    public static void generarPDF(String clienteNombre, String clienteTelefono, String servicioDesc, double precioUnitario, double total, double abono) {
        
        // Se define el nombre del archivo con un timestamp para evitar sobreescritura
        String fechaActual = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String rutaDestino = System.getProperty("user.home") + "/Desktop/Factura_" + clienteNombre.replaceAll(" ", "_") + "_" + fechaActual + ".pdf";

        try {
            Document documento = new Document();
            PdfWriter.getInstance(documento, new FileOutputStream(rutaDestino));
            documento.open();

            // Fuentes
            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK);
            Font fontSubtitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.DARK_GRAY);
            Font fontNormal = FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.BLACK);
            Font fontNotas = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 9, BaseColor.DARK_GRAY);

            // --- ENCABEZADO DE LA AGENCIA ---
            Paragraph titulo = new Paragraph("DÍAZ LORETO PUBLICIDAD\n", fontTitulo); //[cite: 8]
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            Paragraph subtitulo = new Paragraph("Servicios de Marketing Digital y Publicidad\n", fontSubtitulo); //[cite: 8]
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(subtitulo);

            Paragraph infoEmpresa = new Paragraph(
                    "Valle de la Pascua, Estado Guárico\n" + //[cite: 8]
                    "info@diazloretopublicidad.com\n" + //[cite: 8]
                    "WhatsApp: 0412-8880764\n" + //[cite: 8]
                    "www.diazloretopublicidad.com\n\n", fontNormal); //[cite: 8]
            infoEmpresa.setAlignment(Element.ALIGN_CENTER);
            documento.add(infoEmpresa);

            // --- DATOS DEL CLIENTE ---
            documento.add(new Paragraph("EMITIDO A:", fontSubtitulo));
            documento.add(new Paragraph("Cliente: " + clienteNombre, fontNormal));
            documento.add(new Paragraph("Contacto: " + clienteTelefono, fontNormal));
            documento.add(new Paragraph("Fecha de Emisión: " + new SimpleDateFormat("dd/MM/yyyy").format(new Date()) + "\n\n", fontNormal));

            // --- TABLA DE DETALLES ---
            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(100);
            tabla.setWidths(new float[]{4f, 1f, 2f, 2f});

            String[] cabeceras = {"DESCRIPCIÓN", "CANTIDAD", "PRECIO UNIT.", "TOTAL"}; //[cite: 8]
            for (String cabecera : cabeceras) {
                PdfPCell celda = new PdfPCell(new Phrase(cabecera, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BaseColor.WHITE)));
                celda.setBackgroundColor(new BaseColor(44, 62, 80));
                celda.setHorizontalAlignment(Element.ALIGN_CENTER);
                celda.setPadding(5);
                tabla.addCell(celda);
            }

            // Fila de datos
            tabla.addCell(new PdfPCell(new Phrase(servicioDesc, fontNormal)));
            
            PdfPCell celdaCantidad = new PdfPCell(new Phrase("1", fontNormal));
            celdaCantidad.setHorizontalAlignment(Element.ALIGN_CENTER);
            tabla.addCell(celdaCantidad);
            
            PdfPCell celdaPrecio = new PdfPCell(new Phrase("Ref. " + precioUnitario, fontNormal));
            celdaPrecio.setHorizontalAlignment(Element.ALIGN_CENTER);
            tabla.addCell(celdaPrecio);
            
            PdfPCell celdaTotal = new PdfPCell(new Phrase("Ref. " + total, fontNormal)); //[cite: 8]
            celdaTotal.setHorizontalAlignment(Element.ALIGN_CENTER);
            tabla.addCell(celdaTotal);

            documento.add(tabla);
            
            // Fila de Abono (Fuera de la tabla principal para destacar)
            Paragraph abonoParrafo = new Paragraph("\nAbono Inicial Registrado: Ref. " + abono, fontSubtitulo);
            abonoParrafo.setAlignment(Element.ALIGN_RIGHT);
            documento.add(abonoParrafo);

            // --- NOTAS Y MÉTODOS DE PAGO ---
            documento.add(new Paragraph("\n\nObservaciones y métodos de pago:", fontSubtitulo)); //[cite: 8]
            documento.add(new Paragraph("Zelle: sisotu.8@gmail.com", fontNormal)); //[cite: 8]
            documento.add(new Paragraph("Pago Móvil: 04128880764 // Mercantil // C.I. 20.954.683\n", fontNormal)); //[cite: 8]

            Paragraph notaFinal = new Paragraph("\nNOTA: Todos los servicios se inician previo abono del 50% del monto estipulado sin excepción.\n", fontNotas); //[cite: 8]
            notaFinal.setAlignment(Element.ALIGN_CENTER);
            documento.add(notaFinal);
            
            Paragraph agradecimiento = new Paragraph("¡Gracias por contratar nuestros servicios!", fontSubtitulo); //[cite: 8]
            agradecimiento.setAlignment(Element.ALIGN_CENTER);
            documento.add(agradecimiento);

            documento.close();
            
            JOptionPane.showMessageDialog(null, "Factura generada con éxito en el Escritorio.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al generar la factura: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}