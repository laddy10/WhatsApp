package tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static utils.Constantes.*;

import interactions.scroll.ScrollGradual;
import interactions.wait.WaitFor;
import interactions.wait.WaitForResponse;

import java.util.List;

import models.User;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import utils.ContextoST;
import utils.TestDataProvider;

public class SeleccionarLineaConsulta implements Task {

    private final User user = TestDataProvider.getRealUser();

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Contrato st-context: este flujo consulta la linea PREPAGO (numeroPre).
        ContextoST.registrarSegmento("prepago");
        actor.attemptsTo(
                SeleccionarNumero.porUltimos4(user.getNumeroPre()),
                WaitFor.aTime(3000),
                ScrollGradual.bajar(0.25),
                WaitForResponse.withAnyTextFailingOn(
                        57,
                        List.of(
                                OPCIONES_MOSTRADAS_ANTERIORMENTE,
                                TU_RESPUESTA_NO_ES_VALIDA,
                                INGRESAR_OPCION_VALIDA,
                                NO_ENTENDI_TU_MENSAJE
                        ),
                        POLITICA_TRATAMIENTO,
                        AUTORIZACION_TRATAMIENTO,
                        MENU_PRINCIPAL,
                        VER_MENU_PREPAGO
                )
        );
    }

    public static Performable seleccionarLineaConsulta() {
        return instrumented(SeleccionarLineaConsulta.class);
    }
}
