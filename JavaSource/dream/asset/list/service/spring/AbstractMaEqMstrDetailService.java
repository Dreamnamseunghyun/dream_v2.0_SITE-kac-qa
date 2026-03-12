package dream.asset.list.service.spring;

import dream.asset.list.service.MaEqMstrDetailService;



public abstract class AbstractMaEqMstrDetailService implements MaEqMstrDetailService {

	protected MaEqMstrDetailService maEqMstrDetailService;
	
	public AbstractMaEqMstrDetailService(MaEqMstrDetailService maEqMstrDetailService)
	{
		this.maEqMstrDetailService = maEqMstrDetailService;
	}
	

	
}
