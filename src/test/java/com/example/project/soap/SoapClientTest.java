```java
package com.example.project.soap;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.example.project.soap.SoapClient;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.MessageFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private SOAPConnection soapConnection;

    @InjectMocks
    private SoapClient soapClient;

    @BeforeEach
    public void setup() {
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
    }

    @Test
    public void testCallSoap_ValidInput_ReturnsSoapMessage() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";
        when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(getMockSoapMessage());

        // Act
        SOAPMessage response = soapClient.callSoap(fromDate, toDate);

        // Assert
        assertEquals("Mock SOAP Message", response.getSOAPBody().getTextContent());
    }

    @Test
    public void testCallSoap_NullFromDate_ThrowsException() {
        // Arrange
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoap_EmptyToDate_ThrowsException() {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    private SOAPMessage getMockSoapMessage() {
        SOAPMessage message = getMockSoapMessageBuilder().build();
        message.getSOAPBody().setTextContent("Mock SOAP Message");
        return message;
    }

    private SOAPMessageBuilder getMockSoapMessageBuilder() {
        SOAPMessageBuilder builder = MessageFactory.newInstance().createMessage();
        SOAPEnvelope envelope = builder.getSOAPPart().getEnvelope();
        envelope.addNamespaceDeclaration("tem", "http://tempuri.org/");
        SOAPBody body = envelope.getBody();
        SOAPElement method = body.addChildElement("GetTransactionsLog", "tem");
        return builder;
    }
}
```