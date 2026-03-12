package enhance.kac.fly.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.fly.dao.FlightInsResTrendGraphDAO;
import enhance.kac.fly.dto.FlightInsResTrendGraphDTO;
import enhance.kac.fly.service.FlightInsResTrendGraphService;

/**
 * @spring.bean id="flightInsResTrendGraphServiceTarget"
 * @spring.txbn id="flightInsResTrendGraphService"
 * @spring.property name="flightInsResTrendGraphDAO" ref="flightInsResTrendGraphDAO"
 */

public class FlightInsResTrendGraphServiceImpl implements FlightInsResTrendGraphService
{
    private FlightInsResTrendGraphDAO flightInsResTrendGraphDAO = null;

    public FlightInsResTrendGraphDAO getFlightInsResTrendGraphDAO()
    {
        return flightInsResTrendGraphDAO;
    }

    public void setFlightInsResTrendGraphDAO(
            FlightInsResTrendGraphDAO flightInsResTrendGraphDAO)
    {
        this.flightInsResTrendGraphDAO = flightInsResTrendGraphDAO;
    }

    @Override
    public List findGraph(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO, User user)
    {
        return flightInsResTrendGraphDAO.findGraph(flightInsResTrendGraphDTO, user);
    }

    @Override
    public List findAxis(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO, User user)
    {
        return flightInsResTrendGraphDAO.findAxis(flightInsResTrendGraphDTO, user);
    }
    
    
}
