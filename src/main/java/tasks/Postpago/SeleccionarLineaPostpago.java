package tasks.Postpago;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static utils.Constantes.*;
import static utils.ConstantesPost.SI_AUTORIZO;
import static utils.ConstantesPost.VER_Y_PAGAR_FACTURA;

import interactions.scroll.ScrollGradual;
import interactions.wait.WaitFor;
import interactions.wait.WaitForResponse;
import models.User;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import tasks.SeleccionarNumero;
import utils.ContextoST;
import utils.TestDataProvider;

public class SeleccionarLineaPostpago implements Task {

  private final User user = TestDataProvider.getRealUser();

  @Override
  public <T extends Actor> void performAs(T actor) {
    // Contrato st-context: este flujo consulta la linea POSPAGO (numeroPost).
    ContextoST.registrarSegmento("pospago");
    actor.attemptsTo(
            SeleccionarNumero.porUltimos4(user.getNumeroPost()),
            WaitFor.aTime(3000),
            ScrollGradual.bajar(0.25),
            WaitForResponse.withAnyText(
                    POLITICA_TRATAMIENTO,
                    VER_Y_PAGAR_FACTURA,
                    SI_AUTORIZO,
                    AUTORIZACION_TRATAMIENTO,
                    MENU_PRINCIPAL
            )
    );
  }

  public static Performable seleccionarLineaPostpago() {
    return instrumented(SeleccionarLineaPostpago.class);
  }
}
