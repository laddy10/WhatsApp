package tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static userinterfaces.WhatsAppPage.*;
import static userinterfaces.WhatsAppPage.BTN_SI2;
import static userinterfaces.WhatsAppPostpagoPage.*;
import static utils.Constantes.*;

import hooks.ReportHooks;
import interactions.Validaciones.ValidarTexto;
import interactions.Validaciones.ValidarTextoQueContengaX;
import interactions.comunes.Atras;
import interactions.scroll.ScrollGradual;
import interactions.wait.WaitFor;
import interactions.wait.WaitForResponse;

import java.util.List;

import interactions.wait.WaitForTextContains;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import questions.TextoQueContengaX;
import utils.CapturaDePantallaMovil;
import utils.UtilidadesAndroid;

public class ValidarTratamientoDatos implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        List<WebElementFacade> linktratamientodatos =
                LINK_TRATAMIENTO_DATOS.resolveAllFor(actor);

        boolean politicaVisible =
                TextoQueContengaX
                        .verificarTexto(POLITICA_TRATAMIENTO)
                        .answeredBy(actor);

        if (linktratamientodatos.isEmpty()) {

            actor.attemptsTo(
                    ScrollGradual.bajar(0.25),
                    WaitFor.aTime(1000)
            );

            linktratamientodatos =
                    LINK_TRATAMIENTO_DATOS.resolveAllFor(actor);

            politicaVisible =
                    TextoQueContengaX
                            .verificarTexto(POLITICA_TRATAMIENTO)
                            .answeredBy(actor);
        }
        if (politicaVisible || !linktratamientodatos.isEmpty()) {

            CapturaDePantallaMovil.tomarCapturaPantalla(
                    "Seleccionar linea de consulta y Validar politica de tratamientos de datos");
            ReportHooks.registrarPaso(
                    "Seleccionar linea de consulta y Validar politica de tratamientos de datos");

            actor.attemptsTo(
                    ValidarTextoQueContengaX.elTextoContiene(POLITICA_TRATAMIENTO),
                    ValidarTextoQueContengaX.elTextoContiene(URL_TRATAMIENTO_INFORMACION),
                    ValidarTextoQueContengaX.elTextoContiene(URL_PORTAL_CLARO));

        /*    UtilidadesAndroid.abrirLinkEnNavegador(URL_TRATAMIENTO_INFORMACION);

            actor.attemptsTo(
                    WaitFor.aTime(9000),
                    WaitForTextContains.withTextContains(
                            TITULO_TRATAMIENTO_INFORMACION_M,
                            50)
            );


            CapturaDePantallaMovil.tomarCapturaPantalla("Redirección URL Circular Superintendencia");
            ReportHooks.registrarPaso("Redirección URL Circular Superintendencia");

            actor.attemptsTo(Atras.irAtras());

            List<WebElementFacade> lblvistaprevia = LBL_VISTA_PREVIA.resolveAllFor(actor);
            if (!lblvistaprevia.isEmpty()) {
                actor.attemptsTo(Atras.irAtras(), WaitForResponse.withText(URL_PORTAL_CLARO));
            }

            UtilidadesAndroid.abrirLinkEnNavegador(URL_PORTAL_CLARO);

            actor.attemptsTo(
                    WaitForResponse.withText(PERSONAS),
                    ValidarTexto.validarTexto(PERSONAS),
                    ValidarTexto.validarTexto(MAS_DE_CLARO),
                    ValidarTexto.validarTexto(AUTOGESTION_WHATSAPP));

            CapturaDePantallaMovil.tomarCapturaPantalla("Redirección URL Autogestión Claro WhatsApp");
            ReportHooks.registrarPaso("Redirección URL Autogestión Claro WhatsApp");

            actor.attemptsTo(Atras.irAtras());
            */


            List<WebElementFacade> btnsi = BTN_SI2.resolveAllFor(actor);
            List<WebElementFacade> btnsiautorizo = BTN_SI_AUTORIZO.resolveAllFor(actor);
            List<WebElementFacade> btnsiautorizohogar = BTN_SI_AUTORIZO_HOGAR.resolveAllFor(actor);

            int intentosScroll = 0;

            while (btnsi.isEmpty()
                    && btnsiautorizo.isEmpty()
                    && btnsiautorizohogar.isEmpty()
                    && intentosScroll < 3) {

                ReportHooks.registrarPaso(
                        "Los botones de autorización no están visibles. "
                                + "Se realiza scroll para completar la política de tratamiento."
                );

                actor.attemptsTo(
                        ScrollGradual.bajar(0.25),
                        WaitFor.aTime(700)
                );

                btnsi = BTN_SI2.resolveAllFor(actor);
                btnsiautorizo = BTN_SI_AUTORIZO.resolveAllFor(actor);
                btnsiautorizohogar = BTN_SI_AUTORIZO_HOGAR.resolveAllFor(actor);

                intentosScroll++;
            }

            if (!btnsi.isEmpty()) {

                actor.attemptsTo(
                        Click.on(BTN_SI2)
                );

            } else if (!btnsiautorizo.isEmpty()) {

                actor.attemptsTo(
                        Click.on(BTN_SI_AUTORIZO)
                );

            } else if (!btnsiautorizohogar.isEmpty()) {

                actor.attemptsTo(
                        Click.on(BTN_SI_AUTORIZO_HOGAR)
                );

            } else {

                /*
                 * Conservamos BTN_SI como tercera variante,
                 * pero solo después de haber intentado hacer scroll.
                 */
                List<WebElementFacade> btnSiAlternativo =
                        BTN_SI.resolveAllFor(actor);

                if (!btnSiAlternativo.isEmpty()) {

                    actor.attemptsTo(
                            Click.on(BTN_SI)
                    );

                } else {

                    CapturaDePantallaMovil.tomarCapturaPantalla(
                            "No se encontraron botones de autorizacion de tratamiento"
                    );

                    throw new IllegalStateException(
                            "Se detectó la política de tratamiento de datos, "
                                    + "pero no se encontró ningún botón de autorización "
                                    + "después de realizar scroll."
                    );
                }
            }

            actor.attemptsTo(
                    WaitForResponse.withAnyText(58, VER_MENU_PREPAGO, MENU_PRINCIPAL));

        }
    }

    public static Performable validarTratamientoDatos() {
        return instrumented(ValidarTratamientoDatos.class);
    }
}
