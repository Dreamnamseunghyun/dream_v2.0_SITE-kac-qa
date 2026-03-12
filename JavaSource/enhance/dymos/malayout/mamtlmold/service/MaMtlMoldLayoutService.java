package enhance.dymos.malayout.mamtlmold.service;

import java.io.IOException;

import enhance.dymos.malayout.mamtlmold.dto.MaMtlMoldLayoutCommonDTO;

/**
 * 금형layout service
 * @author  kim21017
 * @version $Id: MaMtlMoldLayoutService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaMtlMoldLayoutService
{     
	public String[][] findEquip(MaMtlMoldLayoutCommonDTO maMtlMoldLayoutCommonDTO) throws IOException;
}
