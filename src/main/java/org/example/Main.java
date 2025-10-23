package org.example;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.*;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        try {
            File xmlFile = new File("src/main/resources/magasin.xml");

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(xmlFile);
            XPath xpath = XPathFactory.newInstance().newXPath();

            System.out.println("\n requettes XPATH ");

            // Tous les produits disponibles
            afficherListe(xpath, doc, "/magasin/produits[@disponible='true']/nom/text()",
                    "Produits disponibles");

            // Les produits d’un fournisseur  fournisseurId = 1
            afficherListe(xpath, doc, "/magasin/produits[fournisseurId='1']/nom/text()",
                    "Produits du fournisseur 1");

            // Le nom et le prix des produits dont le prix > 500
            afficherListe(xpath, doc, "/magasin/produits[prix>500]/nom/text()",
                    "Produits coûtant plus de 500");

            // Le nombre total de produits disponibles
            Double count = (Double) xpath.evaluate("count(/magasin/produits[@disponible='true'])", doc, XPathConstants.NUMBER);
            System.out.println("\nNombre total de produits disponibles : " + count.intValue());

            // La liste des fournisseurs
            afficherListe(xpath, doc, "/magasin/fournisseurs/nom/text()",
                    "Liste des fournisseurs");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Méthode d’affichage
    public static void afficherListe(XPath xpath, Document doc, String requete, String titre) throws XPathExpressionException {
        NodeList nodes = (NodeList) xpath.evaluate(requete, doc, XPathConstants.NODESET);
        System.out.println("\n" + titre + " :");
        for (int i = 0; i < nodes.getLength(); i++) {
            System.out.println(" - " + nodes.item(i).getNodeValue());
        }
    }
}
