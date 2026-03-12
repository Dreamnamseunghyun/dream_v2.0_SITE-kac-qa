package enhance.kac.edu.trainrecord.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.LovEduTrainRecordListDTO;

/**
 * LOV 개인자격증 및 근무이력 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduTrainRecordListDAO
{
    public List findList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user,Map<String, String> conditionMap);
    public List findCertList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user);
    public List findWorkList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user);
    public List findWrkgrpList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user);
	public String findTotalCount(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user,
			Map<String, String> conditionMap);
}
