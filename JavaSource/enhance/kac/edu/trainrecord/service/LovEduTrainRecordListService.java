package enhance.kac.edu.trainrecord.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.LovEduTrainRecordListDTO;
import enhance.kac.edu.trainrecord.form.LovEduTrainRecordListForm;

/**
 * LOV 개인자격증 및 근무이력 Service
 * @author  hyosung
 * @version $Id: LovEduTrainRecordListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduTrainRecordListService
{
    List findList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User loginUser, LovEduTrainRecordListForm lovEduTrainRecordListForm);
    List findCertList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User loginUser, LovEduTrainRecordListForm lovEduTrainRecordListForm);
    List findWorkList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User loginUser, LovEduTrainRecordListForm lovEduTrainRecordListForm);
    List findWrkgrpList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User loginUser, LovEduTrainRecordListForm lovEduTrainRecordListForm);
	String findTotalCount(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user,
			LovEduTrainRecordListForm lovEduTrainRecordListForm);
}
