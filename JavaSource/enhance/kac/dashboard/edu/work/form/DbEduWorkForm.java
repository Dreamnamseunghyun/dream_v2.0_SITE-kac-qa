package enhance.kac.dashboard.edu.work.form;

import common.struts.BaseForm;
import enhance.kac.dashboard.edu.work.dto.DbEduWorkDTO;

/**
 * 대시보드 - 유지보수자 현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="dbEduWorkForm"
 */
public class DbEduWorkForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private DbEduWorkDTO dbEduWorkDTO = new DbEduWorkDTO();

    public DbEduWorkDTO getDbEduWorkDTO()
    {
        return dbEduWorkDTO;
    }

    public void setDbEduWorkDTO(
            DbEduWorkDTO dbEduWorkDTO)
    {
        this.dbEduWorkDTO = dbEduWorkDTO;
    }
}
