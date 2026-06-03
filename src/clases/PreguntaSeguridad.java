package clases;

public class PreguntaSeguridad {
	private int idPregunta;
	private String pregunta;
	public PreguntaSeguridad(int idPregunta, String pregunta) {
		
		this.idPregunta = idPregunta;
		this.pregunta = pregunta;
	}
	/**
	 * @return the idPregunta
	 */
	public int getIdPregunta() {
		return idPregunta;
	}
	/**
	 * @param idPregunta the idPregunta to set
	 */
	public void setIdPregunta(int idPregunta) {
		this.idPregunta = idPregunta;
	}
	/**
	 * @return the pregunta
	 */
	public String getPregunta() {
		return pregunta;
	}
	/**
	 * @param pregunta the pregunta to set
	 */
	public void setPregunta(String pregunta) {
		this.pregunta = pregunta;
	}
	@Override
	public String toString() {
		return "PreguntaSeguridad [idPregunta=" + idPregunta + ", pregunta=" + pregunta + ", getIdPregunta()="
				+ getIdPregunta() + ", getPregunta()=" + getPregunta() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}
