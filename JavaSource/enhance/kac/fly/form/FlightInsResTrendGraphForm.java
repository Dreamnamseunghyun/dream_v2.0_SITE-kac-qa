package enhance.kac.fly.form;

import common.struts.BaseForm;
import enhance.kac.fly.dto.FlightInsResTrendGraphDTO;

/**
 * @struts.form name="flightInsResTrendGraphForm"
 */

public class FlightInsResTrendGraphForm extends BaseForm
{
    private FlightInsResTrendGraphDTO flightInsResTrendGraphDTO = new FlightInsResTrendGraphDTO();

    public FlightInsResTrendGraphDTO getFlightInsResTrendGraphDTO()
    {
        return flightInsResTrendGraphDTO;
    }

    public void setFlightInsResTrendGraphDTO(
            FlightInsResTrendGraphDTO flightInsResTrendGraphDTO)
    {
        this.flightInsResTrendGraphDTO = flightInsResTrendGraphDTO;
    }
      
}
