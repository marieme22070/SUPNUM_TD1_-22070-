package com.soa.td1.serveurs;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

@XmlRegistry
public class ObjectFactory {

    private static final QName _CreerServeurRequest_QNAME = new QName("http://soa.td1.com/serveurs", "creerServeurRequest");
    private static final QName _CreerServeurResponse_QNAME = new QName("http://soa.td1.com/serveurs", "creerServeurResponse");
    private static final QName _ListerServeursRequest_QNAME = new QName("http://soa.td1.com/serveurs", "listerServeursRequest");
    private static final QName _ListerServeursResponse_QNAME = new QName("http://soa.td1.com/serveurs", "listerServeursResponse");
    private static final QName _RenommerServeurRequest_QNAME = new QName("http://soa.td1.com/serveurs", "renommerServeurRequest");
    private static final QName _RenommerServeurResponse_QNAME = new QName("http://soa.td1.com/serveurs", "renommerServeurResponse");
    private static final QName _GetStatutRequest_QNAME = new QName("http://soa.td1.com/serveurs", "getStatutRequest");
    private static final QName _GetStatutResponse_QNAME = new QName("http://soa.td1.com/serveurs", "getStatutResponse");
    private static final QName _DemarrerServeurRequest_QNAME = new QName("http://soa.td1.com/serveurs", "demarrerServeurRequest");
    private static final QName _DemarrerServeurResponse_QNAME = new QName("http://soa.td1.com/serveurs", "demarrerServeurResponse");
    private static final QName _ArreterServeurRequest_QNAME = new QName("http://soa.td1.com/serveurs", "arreterServeurRequest");
    private static final QName _ArreterServeurResponse_QNAME = new QName("http://soa.td1.com/serveurs", "arreterServeurResponse");
    private static final QName _SupprimerServeurRequest_QNAME = new QName("http://soa.td1.com/serveurs", "supprimerServeurRequest");
    private static final QName _SupprimerServeurResponse_QNAME = new QName("http://soa.td1.com/serveurs", "supprimerServeurResponse");

    public ObjectFactory() {
    }

    public ServeurType createServeurType() {
        return new ServeurType();
    }

    public CreerServeurRequest createCreerServeurRequest() {
        return new CreerServeurRequest();
    }

    public CreerServeurResponse createCreerServeurResponse() {
        return new CreerServeurResponse();
    }

    public ListerServeursRequest createListerServeursRequest() {
        return new ListerServeursRequest();
    }

    public ListerServeursResponse createListerServeursResponse() {
        return new ListerServeursResponse();
    }

    public RenommerServeurRequest createRenommerServeurRequest() {
        return new RenommerServeurRequest();
    }

    public RenommerServeurResponse createRenommerServeurResponse() {
        return new RenommerServeurResponse();
    }

    public GetStatutRequest createGetStatutRequest() {
        return new GetStatutRequest();
    }

    public GetStatutResponse createGetStatutResponse() {
        return new GetStatutResponse();
    }

    public DemarrerServeurRequest createDemarrerServeurRequest() {
        return new DemarrerServeurRequest();
    }

    public DemarrerServeurResponse createDemarrerServeurResponse() {
        return new DemarrerServeurResponse();
    }

    public ArreterServeurRequest createArreterServeurRequest() {
        return new ArreterServeurRequest();
    }

    public ArreterServeurResponse createArreterServeurResponse() {
        return new ArreterServeurResponse();
    }

    public SupprimerServeurRequest createSupprimerServeurRequest() {
        return new SupprimerServeurRequest();
    }

    public SupprimerServeurResponse createSupprimerServeurResponse() {
        return new SupprimerServeurResponse();
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "creerServeurRequest")
    public JAXBElement<CreerServeurRequest> createCreerServeurRequest(CreerServeurRequest value) {
        return new JAXBElement<>(_CreerServeurRequest_QNAME, CreerServeurRequest.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "creerServeurResponse")
    public JAXBElement<CreerServeurResponse> createCreerServeurResponse(CreerServeurResponse value) {
        return new JAXBElement<>(_CreerServeurResponse_QNAME, CreerServeurResponse.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "listerServeursRequest")
    public JAXBElement<ListerServeursRequest> createListerServeursRequest(ListerServeursRequest value) {
        return new JAXBElement<>(_ListerServeursRequest_QNAME, ListerServeursRequest.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "listerServeursResponse")
    public JAXBElement<ListerServeursResponse> createListerServeursResponse(ListerServeursResponse value) {
        return new JAXBElement<>(_ListerServeursResponse_QNAME, ListerServeursResponse.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "renommerServeurRequest")
    public JAXBElement<RenommerServeurRequest> createRenommerServeurRequest(RenommerServeurRequest value) {
        return new JAXBElement<>(_RenommerServeurRequest_QNAME, RenommerServeurRequest.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "renommerServeurResponse")
    public JAXBElement<RenommerServeurResponse> createRenommerServeurResponse(RenommerServeurResponse value) {
        return new JAXBElement<>(_RenommerServeurResponse_QNAME, RenommerServeurResponse.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "getStatutRequest")
    public JAXBElement<GetStatutRequest> createGetStatutRequest(GetStatutRequest value) {
        return new JAXBElement<>(_GetStatutRequest_QNAME, GetStatutRequest.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "getStatutResponse")
    public JAXBElement<GetStatutResponse> createGetStatutResponse(GetStatutResponse value) {
        return new JAXBElement<>(_GetStatutResponse_QNAME, GetStatutResponse.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "demarrerServeurRequest")
    public JAXBElement<DemarrerServeurRequest> createDemarrerServeurRequest(DemarrerServeurRequest value) {
        return new JAXBElement<>(_DemarrerServeurRequest_QNAME, DemarrerServeurRequest.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "demarrerServeurResponse")
    public JAXBElement<DemarrerServeurResponse> createDemarrerServeurResponse(DemarrerServeurResponse value) {
        return new JAXBElement<>(_DemarrerServeurResponse_QNAME, DemarrerServeurResponse.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "arreterServeurRequest")
    public JAXBElement<ArreterServeurRequest> createArreterServeurRequest(ArreterServeurRequest value) {
        return new JAXBElement<>(_ArreterServeurRequest_QNAME, ArreterServeurRequest.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "arreterServeurResponse")
    public JAXBElement<ArreterServeurResponse> createArreterServeurResponse(ArreterServeurResponse value) {
        return new JAXBElement<>(_ArreterServeurResponse_QNAME, ArreterServeurResponse.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "supprimerServeurRequest")
    public JAXBElement<SupprimerServeurRequest> createSupprimerServeurRequest(SupprimerServeurRequest value) {
        return new JAXBElement<>(_SupprimerServeurRequest_QNAME, SupprimerServeurRequest.class, null, value);
    }

    @XmlElementDecl(namespace = "http://soa.td1.com/serveurs", name = "supprimerServeurResponse")
    public JAXBElement<SupprimerServeurResponse> createSupprimerServeurResponse(SupprimerServeurResponse value) {
        return new JAXBElement<>(_SupprimerServeurResponse_QNAME, SupprimerServeurResponse.class, null, value);
    }
}
