package at.htl.lending.boundary;

import at.htl.lending.service.AlreadyLentException;
import at.htl.lending.service.DeviceNotFoundException;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

// TODO (Aufgabe 4): zwei Methoden mit @ServerExceptionMapper:
//   DeviceNotFoundException -> RestResponse.status(Response.Status.NOT_FOUND, new ErrorDto(e.getMessage()))
//   AlreadyLentException    -> RestResponse.status(Response.Status.CONFLICT,  new ErrorDto(e.getMessage()))
public class ErrorHandlers {
    @ServerExceptionMapper
    public RestResponse<ErrorDto> map(DeviceNotFoundException exception) {
        return RestResponse.status(Response.Status.NOT_FOUND, new ErrorDto(exception.getMessage()));
    }

    @ServerExceptionMapper
    public RestResponse<ErrorDto> map(AlreadyLentException exception) {
        return RestResponse.status(Response.Status.CONFLICT, new ErrorDto(exception.getMessage()));
    }
}