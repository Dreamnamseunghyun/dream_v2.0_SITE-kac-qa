package dream.comm.revision.service;

import common.bean.User;
import dream.comm.revision.form.CommRevForm;

/**
 * 상세 service
 * 
 * @author jung7126
 * @version $Id: CommRevService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
 * @since 1.0
 */
public interface CommRevService
{   
	/**
     * Param 조회
     * @author jung7126
     * @version $Id: CommRevService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevForm
     * @param user
     * @return
     * @throws Exception
     */
    public CommRevForm findDetail(CommRevForm commRevForm, User user) throws Exception;
    /**
     * regislate insert
     * @author jung7126
     * @version $Id: CommRevService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevForm
     * @return
     * @throws Exception
     */
    public int insertRegislate(CommRevForm commRevForm,User user) throws Exception;
    /**
     * revision insert
     * @author jung7126
     * @version $Id: CommRevService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevForm
     * @return
     * @throws Exception
     */
    public int insertRevision(CommRevForm commRevForm,User user) throws Exception;
    /**
     * Regislate Complete
     * @author jung7126
     * @version $Id: CommRevService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevForm
     * @return
     * @throws Exception
     */
    public int completeRegislate(CommRevForm commRevForm,User user) throws Exception;
    /**
     * Revision Complete
     * @author jung7126
     * @version $Id: CommRevService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevForm
     * @return
     * @throws Exception
     */
    public int completeRevision(CommRevForm commRevForm,User user) throws Exception;
    
    public String validRevNo(CommRevForm commRevForm, User user);
    public String validObjectNo(CommRevForm commRevForm, User user);
    public String chedkPendSched(CommRevForm commRevForm, User user);
    public String selectCustomObjectNo(CommRevForm commRevForm, User user);
}
