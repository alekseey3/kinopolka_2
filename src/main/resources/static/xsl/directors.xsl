<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/directors">
        <html>
            <head>
                <title>Режиссёры</title>
                <style>
                    body{font-family:Arial;margin:24px;background:#0f1115;color:#eaeaea}
                    a{color:#f5c542;text-decoration:none}
                    a:hover{text-decoration:underline}
                    table{border-collapse:collapse;width:100%;margin-top:12px}
                    th,td{border:1px solid rgba(255,255,255,.12);padding:10px;vertical-align:top}
                    th{background:#151a22}
                    .nav{margin-bottom:14px}
                    .card{background:#151a22;border:1px solid rgba(255,255,255,.12);padding:14px;border-radius:14px}
                    .muted{color:rgba(255,255,255,.65)}
                </style>
            </head>
            <body>
                <div class="nav card">
                    <b>REST (XML + XSL):</b>
                    <a href="/api/directors?format=xml">Режиссёры</a> |
                    <a href="/api/films?format=xml">Фильмы</a> |
                    <a href="/api/directors?format=json">JSON</a>
                </div>

                <h1>Режиссёры</h1>
                <div class="muted">XML отображается как HTML благодаря XSL.</div>

                <table>
                    <tr>
                        <th>ID</th>
                        <th>ФИО</th>
                        <th>Страна</th>
                        <th>Год рождения</th>
                        <th>Карточка</th>
                        <th>Фильмография</th>
                    </tr>

                    <xsl:for-each select="director">
                        <tr>
                            <td><xsl:value-of select="id"/></td>
                            <td><xsl:value-of select="fullName"/></td>
                            <td><xsl:value-of select="country"/></td>
                            <td><xsl:value-of select="birthYear"/></td>

                            <td>
                                <a>
                                    <xsl:attribute name="href">/api/directors/<xsl:value-of select="id"/>?format=xml</xsl:attribute>
                                    Открыть
                                </a>
                            </td>

                            <td>
                                <a>
                                    <xsl:attribute name="href">/api/directors/<xsl:value-of select="id"/>/films?format=xml</xsl:attribute>
                                    Фильмография
                                </a>
                            </td>
                        </tr>
                    </xsl:for-each>
                </table>

            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
