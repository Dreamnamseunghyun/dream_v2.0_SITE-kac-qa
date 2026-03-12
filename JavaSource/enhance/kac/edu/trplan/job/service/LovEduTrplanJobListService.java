package enhance.kac.edu.trplan.job.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.LovEduTrplanJobListDTO;
import enhance.kac.edu.trplan.job.form.LovEduTrplanJobListForm;

/**
 * LOV 직무교육훈련 Service
 * @author  hyosung
 * @version $Id: LovEduTrplanJobListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduTrplanJobListService
{
    List findList(LovEduTrplanJobListDTO lovEduTrplanJobListDTO, User loginUser, LovEduTrplanJobListForm lovEduTrplanJobListForm);
}
