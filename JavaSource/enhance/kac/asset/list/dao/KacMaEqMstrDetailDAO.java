package enhance.kac.asset.list.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.kac.asset.list.dto.KacMaEqBlockDetailDTO;
import enhance.kac.asset.list.dto.KacMaEqFreqDetailDTO;


/**
 * 추가공통설비 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: KacMaEqFreqDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface KacMaEqMstrDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    //상세 Find
    public KacMaEqFreqDetailDTO findFreqDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
    //무선설비 insert
    public int insertFreqDetail(KacMaEqFreqDetailDTO kacMaEqFreqDetailDTO,User user);
    //무선설비 update
    public int updateFreqDetail(KacMaEqFreqDetailDTO kacMaEqFreqDetailDTO,User user);
    

    //장애물 find
    public KacMaEqBlockDetailDTO findBlockDetail(MaEqMstrCommonDTO maEqMstrCommonDTO,User user);
    //장애물 update
    public int updateBlockDetail(KacMaEqBlockDetailDTO kacMaEqBlockDetailDTO,User user);
    
}