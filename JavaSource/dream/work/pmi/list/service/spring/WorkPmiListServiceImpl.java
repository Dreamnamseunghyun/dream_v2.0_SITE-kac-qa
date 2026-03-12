package dream.work.pmi.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pmi.list.dao.WorkPmiListDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.service.WorkPmiListService;

/**
 * 점검작업 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkPmiListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiListServiceTarget"
 * @spring.txbn id="workPmiListService"
 * @spring.property name="workPmiListDAO" ref="workPmiListDAO"
 */
public class WorkPmiListServiceImpl implements WorkPmiListService
{
    private WorkPmiListDAO workPmiListDAO = null;

    public WorkPmiListDAO getWorkPmiListDAO() {
		return workPmiListDAO;
	}

	public void setWorkPmiListDAO(WorkPmiListDAO workPmiListDAO) {
		this.workPmiListDAO = workPmiListDAO;
	}

	public List findList(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {      
        return workPmiListDAO.findList(workPmiCommonDTO,user);
    }
	
	public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmiListDAO.deleteList(id,compNo);
                result = result + workPmiListDAO.deletePoint(id,compNo);
                
                //점검 더미 데이터 수정
//                result = result + workPmiListDAO.create4wp(id,compNo);
                
//                workPmiListDAO.updateEmgPart(id,compNo);
            }
        return result;
    }
	
    @Override
    public String findTotalCount( WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        return workPmiListDAO.findTotalCount(workPmiCommonDTO,user);
    }
    
    
	public List pmCklistExcelExport(String[] selectRows, String compNo) throws Exception{
        String selectId = "";
        if(!selectRows.equals(null))
            for(String id : selectRows)
            {
            	selectId = selectId + id;
            }
        
        return workPmiListDAO.pmCklistExcelExport(selectId,compNo);
    }
	
	public List pmCkresultExcelExport(WorkPmiCommonDTO workPmiCommonDTO, User user) throws Exception{

        return workPmiListDAO.pmCkresultExcelExport(workPmiCommonDTO, user);
    }
	
	@Override
	public List getPmCklistHeader()
	{
		String[] id = new String[18];
        id[0] = "pminslistId";
        id[1] = "equipDesc";
        id[2] = "pmDesc";
        id[3] = "startDate";
        id[4] = "pmiFromTime";
        id[5] = "endDate";
        id[6] = "pmiToTime";
        id[7] = "workTime";
        id[8] = "empNo";
        id[9] = "pmInsPointId";
        id[10] = "pmPointDesc";
        id[11] = "checkTypeDesc";
        id[12] = "rsltStatusDesc";
        id[13] = "resultVal";
        id[14] = "checkMin";
        id[15] = "checkBasisVal";
        id[16] = "checkMax";
        id[17] = "uom";

        int[] width = new int[18];
        width[0] = 100;
        width[1] = 100;
        width[2] = 250;
        width[3] = 100;
        width[4] = 100;
        width[5] = 100;
        width[6] = 100;
        width[7] = 100;
        width[8] = 100;
        width[9] = 100;
        width[10] = 250;
        width[11] = 100;
        width[12] = 100;
        width[13] = 100;
        width[14] = 100;
        width[15] = 100;
        width[16] = 100;
        width[17] = 100;

        String[] value = new String[18];
        value[0] = "작업결과번호";
        value[1] = "시설명";
        value[2] = "점검명";
        value[3] = "점검시작일자(*)";
        value[4] = "점검시작시간(*)";
        value[5] = "점검종료일자(*)";
        value[6] = "점검종료시간(*)";
        value[7] = "작업시간";
        value[8] = "사번(*)";
        value[9] = "점검항목번호";
        value[10] = "점검항목";
        value[11] = "수치/판정";
        value[12] = "점검결과(GD/BD)(*)";
        value[13] = "점검값(*)";
        value[14] = "하한치";
        value[15] = "표준치";
        value[16] = "상한치";
        value[17] = "단위";
		
		return workPmiListDAO.getPmCklistHeader(id, width, value);
	}
}

