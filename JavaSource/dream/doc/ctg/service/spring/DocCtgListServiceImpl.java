package dream.doc.ctg.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.doc.ctg.dao.DocCtgListDAO;
import dream.doc.ctg.dto.DocCtgCommonDTO;
import dream.doc.ctg.service.DocCtgListService;


/**
 * 문서분류체계 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="docCtgListServiceTarget"
 * @spring.txbn id="docCtgListService"
 * @spring.property name="docCtgListDAO" ref="docCtgListDAO"
 */
public class DocCtgListServiceImpl implements DocCtgListService
{
    private DocCtgListDAO docCtgListDAO = null;

    public DocCtgListDAO getDocCtgListDAO() 
    {
		return docCtgListDAO;
	}

	public void setDocCtgListDAO(DocCtgListDAO docCtgListDAO) 
	{
		this.docCtgListDAO = docCtgListDAO;
	}

    public List findList(DocCtgCommonDTO docCtgCommonDTO)
    {      
        List list = docCtgListDAO.findList(docCtgCommonDTO);
        
        List resultList = new ArrayList();
        List clonedList = new ArrayList();
        
        String locId;
        String pLocId;
        String minLvl;
        String curLvl;
        Map resultM = null;
        List subList = null;
        
        clonedList.addAll(list);
        
        if(list != null)
        for(Object resultMap : list)
        {
            resultM = (Map)resultMap;
            
            locId = String.valueOf(resultM.get("DOCCTGID"));
            pLocId = String.valueOf(resultM.get("PDOCCTGID"));
            minLvl = String.valueOf(resultM.get("MINLVL"));
            curLvl = String.valueOf(resultM.get("LVL"));
            
            if(curLvl.equals(minLvl))
            {
            	clonedList.remove(resultM);
                subList = getSubList(locId, clonedList, "PDOCCTGID", "DOCCTGID");
                if(subList.size() > 0)
                {
                    resultM.put("rows", subList);
                }

                resultList.add(resultM);
            }
            else clonedList.remove(resultM);
            
        }
        return resultList;
        
    }
    
    public List getSubList(String pCode, List resultList, String pCodeCol, String codeCol)
	{
	    List subList = new ArrayList();
	    List parentList = new ArrayList();
	    Map rMap = null;
	    List list = null;
	    String eqLocId;
	    
	    parentList.addAll(resultList);
	    
	    //Parent Equip Location Code 가 0인 Equipment를 찾아주세요.
        for(Object object : resultList)
        {
            rMap = (Map)object;
            if(String.valueOf(rMap.get(pCodeCol)).equals(pCode))
            {
                eqLocId = String.valueOf(rMap.get(codeCol));
                parentList.remove(rMap);
                
                list = getSubList(eqLocId, parentList, pCodeCol, codeCol);

                rMap.put("rows", list);
                subList.add(rMap);
            }
        }
        
        return subList;
	}
	
	public int deleteList(String compNo, String[] deleteRows, User loginUser) throws Exception
	{
        int result = 0;


        for(int i = 0; deleteRows.length > i ; i++)
        {
        	result = docCtgListDAO.deleteList(compNo, deleteRows[i]);
        }
        
        return result;
    }
}

