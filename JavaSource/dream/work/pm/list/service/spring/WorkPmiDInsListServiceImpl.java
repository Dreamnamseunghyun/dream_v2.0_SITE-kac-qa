package dream.work.pm.list.service.spring;

import java.util.List;

import common.bean.User;
import common.util.CommonUtil;
import dream.work.pm.list.dao.WorkPmiDInsListDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;
import dream.work.pm.list.service.WorkPmiDInsDetailService;
import dream.work.pm.list.service.WorkPmiDInsListService;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;

/**
 * WorkPmiDIns Page - List Service implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiDInsListServiceTarget"
 * @spring.txbn id="workPmiDInsListService"
 * @spring.property name="workPmiDInsListDAO" ref="workPmiDInsListDAO"
 */
public class WorkPmiDInsListServiceImpl implements WorkPmiDInsListService
{
    private WorkPmiDInsListDAO workPmiDInsListDAO = null;

    public List findList(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception
    {      
        return workPmiDInsListDAO.findList(workPmiDInsCommonDTO,user);
    }

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmiDInsListDAO.deleteList(id, user);
            }
        return result;
    }

    public WorkPmiDInsListDAO getWorkPmiDInsListDAO() {
        return workPmiDInsListDAO;
    }

    public void setWorkPmiDInsListDAO(WorkPmiDInsListDAO workPmiDInsListDAO) {
        this.workPmiDInsListDAO = workPmiDInsListDAO;
    }    
    
    public String findTotalCount(WorkPmiDInsCommonDTO workPmiDInsCommonDTO,User user)  throws Exception
    {
        return workPmiDInsListDAO.findTotalCount(workPmiDInsCommonDTO, user);
    }

    /**
     * 양식대로 점검목록 Excel 다운로드(선택행) - DINS
     */
    public List pmCklistExcelExport(String[] selectRows, String compNo) throws Exception
    {
        String selectId = "";
        if(!selectRows.equals(null))
        {
            for(String id : selectRows)
            {
                selectId = selectId + id;
            }
        }
        return workPmiDInsListDAO.pmCklistExcelExport(selectId, compNo);
    }

    public List getPmCklistHeader() throws Exception
    {
        String[] id = new String[18];
        id[0] = "pmInsDListId";
        id[1] = "equipDesc";
        id[2] = "pmDesc";
        id[3] = "startDate";
        id[4] = "pmiFromTime";
        id[5] = "endDate";
        id[6] = "pmiToTime";
        id[7] = "workTime";
        id[8] = "empNo";
        id[9] = "pmInsDPointId";
        id[10] = "pmPointDesc";
        id[11] = "checkTypeDesc";
        id[12] = "rsltStatusDesc";
        id[13] = "resultVal";
        id[14] = "checkMin";
        id[15] = "checkBasisVal";
        id[16] = "checkMax";
        id[17] = "uom";

        int[] width = new int[18];
        width[0]=100; width[1]=100; width[2]=250; width[3]=100; width[4]=100;
        width[5]=100; width[6]=100; width[7]=100; width[8]=100; width[9]=100;
        width[10]=250; width[11]=100; width[12]=100; width[13]=100; width[14]=100;
        width[15]=100; width[16]=100; width[17]=100;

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

        return workPmiDInsListDAO.getPmCklistHeader(id, width, value);
    }

    @Override
    public int cancelList(String[] selectRows, User user) throws Exception {
        int result = 0;
        if(!selectRows.equals(null)) {
            for(String pminsdlistId : selectRows)
            {
                WorkPmiDInsDetailService workPmiDInsDetailService = (WorkPmiDInsDetailService) CommonUtil.getBean("workPmiDInsDetailService", user);
                WorkPmiDInsDetailDTO workPmiDInsDetailDTO = new WorkPmiDInsDetailDTO();
                workPmiDInsDetailDTO.setPmInsDListId(pminsdlistId);
                String isEqLoc = workPmiDInsDetailService.checkEqLoc(workPmiDInsDetailDTO, user);

                String checkApprStatus = workPmiDInsDetailService.valWorkResultApprStatus(workPmiDInsDetailDTO, user);

                if("1".equals(isEqLoc) && "-1".equals(checkApprStatus)) {
                    WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
                    workPmiDInsCommonDTO.setPmInsDListId(pminsdlistId);
                    workPmiDInsDetailDTO = workPmiDInsDetailService.findDetail(workPmiDInsCommonDTO, user);
                    if("C".equals(workPmiDInsDetailDTO.getSchedStatusId())){
                        result += workPmiDInsDetailService.cancelComplete(workPmiDInsDetailDTO, user);
                    }
                }
            }
        }

        return result;
    }


    public List pmCkresultExcelExport(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception{

        return workPmiDInsListDAO.pmCkresultExcelExport(workPmiDInsCommonDTO, user);
    }

}
