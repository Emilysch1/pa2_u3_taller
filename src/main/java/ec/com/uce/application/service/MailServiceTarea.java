package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;

@Dependent
public class MailServiceTarea implements Runnable { // quiero q se ejecute en un hilo especifico

    private MailService mailService;

    private Mail mail;

    public void setMailService(MailService mailService) {
        this.mailService = mailService;
    }

    public MailService getMailService() {
        return mailService;
    }

    public void setMail(Mail mail) {
        this.mail = mail;
    }

    public Mail getMail() {
        return mail;
    }

   /* public MailServiceTarea(Mail mail, MailService mailService) {
        this.mail = mail;
        this.mailService = mailService;

    }*/

    @Override
    public void run() {
        System.out.println("Nombre del Hilo" + Thread.currentThread().getName());
        this.mailService.guardar(this.mail);
        System.out.println("Fin del hilo");

    }
}
