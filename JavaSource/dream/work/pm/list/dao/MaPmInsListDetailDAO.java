package dream.work.pm.list.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.work.pm.list.dto.MaPmInsListDetailDTO;

/**
 * 상세 dao
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 */
public interface MaPmInsListDetailDAO extends BaseJdbcDaoSupportIntf
{
	public MaPmInsListDetailDTO findSchedDetail(String pminsschedId, User user);
	public int insertPminslist(MaPmInsListDetailDTO maPmInsDetailDTO, User user);
	public int insertPminspoint(MaPmInsListDetailDTO maPmInsDetailDTO, User user);
	public int updatePminssched(MaPmInsListDetailDTO maPmInsDetailDTO, User user);
}