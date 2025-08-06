import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import okhttp3.*;

public class TranslateServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String text = request.getParameter("text");
        String targetLang = request.getParameter("lang");

        String apiKey = "YOUR_GOOGLE_TRANSLATE_API_KEY"; // Replace this

        OkHttpClient client = new OkHttpClient();

        RequestBody body = RequestBody.create(
            "{"q":"" + text + "","target":"" + targetLang + ""}",
            MediaType.parse("application/json")
        );

        Request httpRequest = new Request.Builder()
            .url("https://translation.googleapis.com/language/translate/v2?key=" + apiKey)
            .post(body)
            .build();

        Response apiResponse = client.newCall(httpRequest).execute();
        String responseData = apiResponse.body().string();

        String translated = responseData.split(""translatedText":"")[1].split(""")[0];

        response.setContentType("text/plain");
        response.getWriter().write(translated);
    }
}
