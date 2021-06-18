package es.gossan.telefonia.mm.reseller.app.controllers;

import java.io.ByteArrayInputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.services.cdrs.CDRService;

@Controller()
@RequestMapping("/cdr")
public class ControllerCDR {

    @Autowired
    private CDRService cdrService;
    @Autowired
    private MessagesUtils messagesUtils;

    @RequestMapping(path = "/run", produces = "application/json")
    @ResponseBody
    public String runDownload() {
        cdrService.recoveryCDRS();
        return "ok";
    }

    @RequestMapping("/list")
    public ModelAndView showList() {

        ModelAndView view = new ModelAndView(Constantes.Vistas.CDRS_DOWNLOAD);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_CDRS));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_CDRS_DOWNLOAD));
        view.addObject(Constantes.Atributos.LIST, cdrService.downloadList());
        return view;
    }

    @GetMapping("/download/{filename}")
    public ResponseEntity<InputStreamResource> downloadFile(@PathVariable String filename) {
        try {
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + filename).contentType(MediaType.TEXT_PLAIN)
                    .body(new InputStreamResource(cdrService.getFile(filename)));
        } catch (RuleException re) {
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + filename).contentType(MediaType.TEXT_PLAIN)
                    .body(new InputStreamResource(new ByteArrayInputStream(new byte[] {})));
            // return ResponseEntity.noContent().build();
        }
    }
}
