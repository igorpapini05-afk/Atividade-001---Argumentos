import java.text.Normalizer;

public class CalculadoraPalavras 
{
    public static void main(String[] args) 
    {
        if(args.length == 0)
            {
                return;
            }

        int qtdPalavras = args.length;
        int qtdVogais = QtdVogais(args);

        System.out.println("Vogais: "+ qtdVogais);
        System.out.println("Quantidade de Palavras: " + qtdPalavras);
        PalavrasImparouPar(args);
        
    }

    public static void PalavrasImparouPar(String[] vetor)
    {
        int palavrasImpares = 0;
        int palavrasPares = 0;

        for (int palavra = 0;palavra < vetor.length;palavra++)
        {
            byte letras = 0;
            for (int letra = 0; letra < vetor[palavra].length(); letra++) 
            {
                letras++;
            }

            if((letras %2) == 0)
                {
                    palavrasPares++;
                }
                else
                    {
                        palavrasImpares++;
                    }
        }

        System.out.println("Palavras Impares: " + palavrasImpares);
        System.out.println("Palavras Pares: "+palavrasPares);
    }

    public static int QtdVogais(String[] vetor)
    {
        int qtd = 0;

        for (int i = 0; i < vetor.length; i++) 
        {
            for (int letra = 0; letra < vetor[i].length(); letra++) 
            {
                vetor[i] = vetor[i].toLowerCase();
                switch (vetor[i].charAt(letra)) 
                {
                    case 'a','e','i','o','u':
                        qtd++;
                        break;
                
                    default:
                        break;
                }
            }
        }
        return qtd;
    }
}
