package br.edu.ifal.comodatohub.valueobject;

/*
 * =====================================================================
 *  ENUM StatusEquipamento - AS SITUAÇÕES POSSÍVEIS
 * =====================================================================
 *  Um enum é uma lista FIXA de valores. Assim o status só pode ser
 *  um destes três, e não qualquer texto digitado errado.
 * =====================================================================
 */
public enum StatusEquipamento {
    DISPONIVEL,   // pode ser emprestado
    EMPRESTADO,   // está com alguém
    MANUTENCAO    // está em conserto
}
