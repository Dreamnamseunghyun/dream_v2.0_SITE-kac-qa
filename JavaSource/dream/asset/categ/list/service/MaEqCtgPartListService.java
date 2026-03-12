package dream.asset.categ.list.service;

import java.util.List;

/**
 * 설비종류별 부품  목록
 * @author  kim21017
 * @version $Id: MaEqCtgPartListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqCtgPartListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaEqCtgPartListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param compNo
     * @throws Exception
     */
    public List findPartList(String eqCtgId, String compNo);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: MaEqCtgPartListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deletePartList(String[] deleteRows, String compNo) throws Exception;

}
