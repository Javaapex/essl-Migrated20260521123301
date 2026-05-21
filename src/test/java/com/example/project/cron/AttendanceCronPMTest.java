```java
package com.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    public void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    public void sendDailyEmail_NoArgs_SendEmail() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    public void sendDailyEmail_ThrowsException_LogError() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    public void sendWeeklyEmail_ValidDates_SendWeeklyEmail() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenReturn("Weekly email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(any());
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(currentMonday.toString(), "Cron");
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    public void sendWeeklyEmail_ThrowsException_LogError() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(any());
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(currentMonday.toString(), "Cron");
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    public void sendWeeklyEmail_PreviousWeek_SendWeeklyEmail() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        LocalDate previousMonday = currentMonday.minusWeeks(1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenReturn("Weekly email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(any());
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(previousMonday.toString(), "Cron");
        verifyNoMoreInteractions(attendanceController);
    }
}
```