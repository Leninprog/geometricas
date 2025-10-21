package com.figuras.geometricas.Controller;

import com.figuras.geometricas.Services.FiguraScriptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/script")
public class ScriptController {

    @Autowired
    private FiguraScriptService scriptService;

    @GetMapping("/ejecutar")
    public Object ejecutarScriptPorUrl(
            @RequestParam String nombre,
            @RequestParam(required = false) String codigo,
            @RequestParam double[] parametros) {

        if (codigo == null || codigo.isEmpty()) {
            return scriptService.ejecutarScript(nombre, "", parametros);
        }
        return scriptService.ejecutarScript(nombre, codigo, parametros);
    }

    @PostMapping("/ejecutar")
    public Object ejecutarScriptPost(@RequestBody ScriptRequest request) {
        return scriptService.ejecutarScript(request.getNombre(), request.getCodigo(), request.getParametros());
    }

}
