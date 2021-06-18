package es.gossan.telefonia.mm.reseller.app.controllers;

import java.beans.PropertyEditorSupport;

import org.apache.commons.lang3.StringUtils;

import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;

class CustomBonoTypeEditor extends PropertyEditorSupport {
    @Override
    public String getAsText() {
        Bono bono = (Bono) getValue();
        return bono == null ? "" : bono.getId();
    }

    @Override
    public void setAsText(String text) throws IllegalArgumentException {
        setValue(Bono.builder().id(StringUtils.trim(text)).build());
    }

}