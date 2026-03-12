package dream.comm.revision.service.spring;

import dream.comm.revision.service.CommRevService;

public abstract class AbstractCommRevService implements CommRevService {

	protected CommRevService commRevService;
	
	public AbstractCommRevService(CommRevService commRevService)
	{
		this.commRevService = commRevService;
	}
}
