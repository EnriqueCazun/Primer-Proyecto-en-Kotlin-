package utils

import jakarta.mail.*
import jakarta.mail.internet.InternetAddress
import jakarta.mail.internet.MimeMessage
import java.util.Properties

object EmailSender {

    private const val remitente = "enriquecazun1@gmail.com"
    private const val password = "fryf pmej evpa mabr"

    fun enviarFactura(destinatario: String, contenido: String) {

        val props = Properties()

        props["mail.smtp.auth"] = "true"
        props["mail.smtp.starttls.enable"] = "true"
        props["mail.smtp.host"] = "smtp.gmail.com"
        props["mail.smtp.port"] = "587"

        val session = Session.getInstance(props,
            object : Authenticator() {
                override fun getPasswordAuthentication(): PasswordAuthentication {
                    return PasswordAuthentication(remitente, password)
                }
            })

        try {

            val mensaje = MimeMessage(session)

            mensaje.setFrom(InternetAddress(remitente))
            mensaje.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(destinatario)
            )

            mensaje.subject = "Factura de compra"

            mensaje.setText(contenido)

            Transport.send(mensaje)

            println("Factura enviada correctamente a $destinatario")

        } catch (e: Exception) {

            println("Error enviando correo: ${e.message}")

        }

    }
}