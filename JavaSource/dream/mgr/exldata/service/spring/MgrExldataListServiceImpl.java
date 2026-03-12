package dream.mgr.exldata.service.spring;

import java.util.List;

import common.bean.User;
import common.exception.SqlIgnoreException;
import dream.mgr.exldata.dao.MgrExldataListDAO;
import dream.mgr.exldata.dto.MgrExldataCommonDTO;
import dream.mgr.exldata.service.MgrExldataListService;

/**
 * Excel Data Upload - List Service implements
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 * @spring.bean id="mgrExldataListServiceTarget"
 * @spring.txbn id="mgrExldataListService"
 * @spring.property name="mgrExldataListDAO" ref="mgrExldataListDAO"
 */
public class MgrExldataListServiceImpl implements MgrExldataListService
{
	private MgrExldataListDAO mgrExldataListDAO = null;

	public List findExldataList(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    {      
	    List excelColList = mgrExldataListDAO.findExcelColList(mgrExldataCommonDTO, user);
	    mgrExldataCommonDTO.setExcelColList(excelColList);
        return mgrExldataListDAO.findExldataList(mgrExldataCommonDTO,user);
    }

	public int deleteExldataList( String table, String[] deleteRows, User user) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + mgrExldataListDAO.deleteExldataList(table, id, user);
            }
        return result;
    }

	public MgrExldataListDAO getMgrExldataListDAO() {
		return mgrExldataListDAO;
	}

	public void setMgrExldataListDAO(MgrExldataListDAO mgrExldataListDAO) {
		this.mgrExldataListDAO = mgrExldataListDAO;
	}
	public String findTotalCount(MgrExldataCommonDTO mgrExldataCommonDTO,User user) throws Exception
    {
        return mgrExldataListDAO.findTotalCount(mgrExldataCommonDTO, user);
    }
	
	public List getDummyHeader(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception {
	    return mgrExldataListDAO.getDummyHeader(mgrExldataCommonDTO, user);
	}
	
	public List findExcelHeader(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    {
        return mgrExldataListDAO.findExcelHeader(mgrExldataCommonDTO,user);
    }

	@Override
	public void uploadData(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception {
		
		String pgmName = mgrExldataListDAO.findPgmName(mgrExldataCommonDTO, user);
		try {
			mgrExldataListDAO.uploadData(pgmName, user);
        }catch(SqlIgnoreException e){
            e.printStackTrace();
        }
	}
}

