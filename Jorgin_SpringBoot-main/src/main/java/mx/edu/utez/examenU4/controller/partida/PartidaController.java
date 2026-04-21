package mx.edu.utez.examenU4.controller.partida;

import mx.edu.utez.examenU4.controller.partida.dto.IniciarPartidaDTO;
import mx.edu.utez.examenU4.model.jugador.Jugador;
import mx.edu.utez.examenU4.model.partida.Partida;
import mx.edu.utez.examenU4.model.tiro.Tiro;
import mx.edu.utez.examenU4.service.PartidaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partida")
@CrossOrigin({"*"})
public class PartidaController {

    private final PartidaService partidaService;

    public PartidaController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    @PostMapping("/iniciar")
    public Partida iniciarPartida(@RequestBody IniciarPartidaDTO dto) {
        return partidaService.iniciarPartida(dto);
    }

    @PostMapping("/tiro/{partidaId}")
    public Tiro realizarTiro(@PathVariable Long partidaId) {
        return partidaService.realizarTiro(partidaId);
    }

    @PutMapping("/finalizar/{partidaId}")
    public Partida finalizarPartidaManual(@PathVariable Long partidaId) {
        return partidaService.finalizarPartidaManual(partidaId);
    }

    @PutMapping("/recargar/{jugadorId}")
    public Jugador recargarSaldo(@PathVariable Long jugadorId, @RequestParam double monto) {
        return partidaService.recargarSaldo(jugadorId, monto);
    }

    @GetMapping("/historial/{jugadorId}")
    public List<Partida> obtenerHistorialPartidas(@PathVariable Long jugadorId) {
        return partidaService.obtenerHistorialPartidas(jugadorId);
    }

}
