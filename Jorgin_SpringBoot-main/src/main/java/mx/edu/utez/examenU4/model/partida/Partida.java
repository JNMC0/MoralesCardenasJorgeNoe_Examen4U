package mx.edu.utez.examenU4.model.partida;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.utez.examenU4.model.jugador.Jugador;

import java.time.LocalDate;

@Entity
@Table(name = "partida")
@Getter
@Setter
@NoArgsConstructor
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    @ManyToOne
    @JoinColumn(name = "id_jugador")
    private Jugador jugador;

    private double apuesta;

}
