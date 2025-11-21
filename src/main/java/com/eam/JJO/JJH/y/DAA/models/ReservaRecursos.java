package com.eam.JJO.JJH.y.DAA.models;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "reserva_recurso")
@IdClass(ReservaRecursos.ReservationResourcePK.class)
public class ReservaRecursos implements Serializable {

    @Id
    @Column(name = "id_reserva")
    private Long idReserva;

    @Id
    @Column(name = "id_recurso")
    private Long idRecurso;

    @ManyToOne
    @MapsId("idReserva")
    @JoinColumn(name = "id_reserva", insertable = false, updatable = false)
    private Reserva reserva;

    @ManyToOne
    @MapsId("idRecurso")
    @JoinColumn(name = "id_recurso", insertable = false, updatable = false)
    private Recurso recurso;


    public ReservaRecursos() {}

    public ReservaRecursos(Reserva reserva, Recurso recurso) {
        this.reserva = reserva;
        this.recurso = recurso;
        this.idReserva = reserva.getId();
        this.idRecurso = recurso.getId();
    }


    public Long getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Long idReserva) {
        this.idReserva = idReserva;
    }

    public Long getIdRecurso() {
        return idRecurso;
    }

    public void setIdRecurso(Long idRecurso) {
        this.idRecurso = idRecurso;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
        this.idReserva = reserva.getId();
    }

    public Recurso getRecurso() {
        return recurso;
    }

    public void setRecurso(Recurso recurso) {
        this.recurso = recurso;
        this.idRecurso = recurso.getId();
    }


    public static class ReservationResourcePK implements Serializable {
        private Long idReserva;
        private Long idRecurso;

        public ReservationResourcePK() {}

        public ReservationResourcePK(Long idReserva, Long idRecurso) {
            this.idReserva = idReserva;
            this.idRecurso = idRecurso;
        }


        public Long getIdReserva() {
            return idReserva;
        }

        public void setIdReserva(Long idReserva) {
            this.idReserva = idReserva;
        }

        public Long getIdRecurso() {
            return idRecurso;
        }

        public void setIdRecurso(Long idRecurso) {
            this.idRecurso = idRecurso;
        }


        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ReservationResourcePK)) return false;
            ReservationResourcePK that = (ReservationResourcePK) o;
            return Objects.equals(idReserva, that.idReserva) &&
                    Objects.equals(idRecurso, that.idRecurso);
        }

        @Override
        public int hashCode() {
            return Objects.hash(idReserva, idRecurso);
        }
    }
}
