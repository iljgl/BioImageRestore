package org.BioImageRestore.help;

/**
 * HTML help content for the Deconvolution plugin.
 *
 * <p>The help pages cover:
 * <ul>
 *   <li>Optical parameters (emission wavelength, NA, pixel size, iterations)</li>
 *   <li>PSF theory (scalar Debye approximation)</li>
 *   <li>Choice of deconvolution algorithm (Richardson‑Lucy vs. Accelerated Landweber)</li>
 *   <li>Optional output of the theoretical PSF image</li>
 * </ul>
 *
 * <p>All pages are in plain English. Internal links use the same topic
 * strings as the UI help buttons, so navigation stays inside the
 * HelpBrowser window. External links are provided as clickable URLs.
 */
public class DeconvolutionHelpPages implements HelpPages {

    private static final String CSS =
            "<style>"
                    + "body{font-family:'Segoe UI',Arial,sans-serif;font-size:13px;margin:16px;line-height:1.5;color:#222;}"
                    + "h2{font-size:16px;margin-top:0;border-bottom:1px solid #cccccc;padding-bottom:4px;}"
                    + "a{color:#0000cc;text-decoration:none;}"
                    + "a:hover{text-decoration:underline;}"
                    + ".formula{font-family:Georgia,serif;font-style:italic;margin:12px 0;padding:8px;"
                    + "background:#f6f6f6;border-left:3px solid #0066cc;}"
                    + ".range{font-size:12px;color:#444444;margin-top:6px;}"
                    + ".ref{font-size:12px;color:#555555;margin-top:14px;}"
                    + "ul{margin:6px 0 6px 18px;}"
                    + "</style>";

    @Override
    public String getPage(String topic) {
        switch (topic) {
            case "emWavelength":
                return page("Emission wavelength", bodyEmWavelength());
            case "numericalAperture":
                return page("Numerical aperture (NA)", bodyNumericalAperture());
            case "pixelSize":
                return page("Pixel size", bodyPixelSize());
            case "iterations":
                return page("Iterations", bodyIterations());
            case "psfTheory":
                return page("PSF theory", bodyPsfTheory());
            case "richardsonLucy":
                return page("Richardson-Lucy (Poisson)", bodyRichardsonLucy());
            case "acceleratedLandweber":
                return page("Accelerated Landweber (Gaussian)", bodyAcceleratedLandweber());
            case "showPsf":
                return page("Output theoretical PSF", bodyShowPsf());
            default:
                return page("Not found",
                        "<p>No help page for topic: <b>" + topic + "</b></p>");
        }
    }

    // ---------- HTML shell helpers ----------

    private String page(String title, String body) {
        return "<html><head>" + CSS + "</head><body>"
                + "<h2>" + title + "</h2>"
                + body
                + "</body></html>";
    }

    private String seeAlso(String... links) {
        StringBuilder sb = new StringBuilder("<p><b>See also:</b> ");
        for (int i = 0; i < links.length; i++) {
            String[] kv = links[i].split("\\|");
            sb.append("<a href='").append(kv[0]).append("'>").append(kv[1]).append("</a>");
            if (i < links.length - 1) {
                sb.append(", ");
            }
        }
        sb.append(".</p>");
        return sb.toString();
    }

    private String references(String... entries) {
        StringBuilder sb = new StringBuilder(
                "<p class='ref'><b>References</b></p><ol class='ref'>");
        for (String entry : entries) {
            sb.append("<li>").append(entry).append("</li>");
        }
        sb.append("</ol>");
        return sb.toString();
    }

    // ---------- recA: Optical parameter pages ----------

    private String bodyEmWavelength() {
        return "<p>The <b>emission wavelength</b> is the wavelength of the fluorescence "
                + "light that reaches the detector after the fluorophore has been excited. "
                + "It is expressed in micrometers (&micro;m).</p>"
                + "<p><b>Why emission and not excitation?</b> In widefield fluorescence "
                + "microscopy (EPI, TIRF, HILO) the laser or LED only excites the "
                + "fluorophores. The light that actually passes the objective aperture, "
                + "diffracts, and forms the point spread function (PSF) is the fluorescence "
                + "emission light. Excitation light is blocked by the dichroic mirror and "
                + "the emission filter. Therefore the wavelength used for widefield "
                + "deconvolution must be the <b>emission</b> wavelength "
                + "&lambda;<sub>em</sub>, not the laser excitation wavelength "
                + "&lambda;<sub>ex</sub>.</p>"
                + "<p><b>What value should I enter?</b> Fluorescence emission is a broad "
                + "spectrum, not a single line. The exact effective PSF is a weighted "
                + "average over the emission spectrum transmitted by the emission filter. "
                + "For this single-wavelength PSF generator, enter a representative "
                + "<b>emission wavelength</b>:</p>"
                + "<ul>"
                + "<li>the <b>emission peak</b> of your dye (from its datasheet or FPbase), "
                + "or</li>"
                + "<li>the <b>intensity-weighted centroid</b> of "
                + "Em(&lambda;)&middot;T<sub>filter</sub>(&lambda;)&middot;Q<sub>C</sub>(&lambda;), "
                + "or</li>"
                + "<li>for a narrow emission filter, the <b>central wavelength of the "
                + "emission filter</b>.</li>"
                + "</ul>"
                + "<p>Typical emission wavelengths for common fluorescence channels:</p>"
                + "<ul>"
                + "<li>DAPI (405 nm excitation) &rarr; emission &asymp; 460 nm "
                + "= 0.460 &micro;m</li>"
                + "<li>GFP (488 nm excitation) &rarr; emission &asymp; 510 nm "
                + "= 0.510 &micro;m</li>"
                + "<li>mCherry / RFP (561 nm excitation) &rarr; emission &asymp; "
                + "580&ndash;610 nm = 0.580&ndash;0.610 &micro;m</li>"
                + "<li>Cy5 (647 nm excitation) &rarr; emission &asymp; 670 nm "
                + "= 0.670 &micro;m</li>"
                + "</ul>"
                + "<p>The default value of 0.600 &micro;m is only an example emission "
                + "wavelength (yellow-orange channel); always replace it with the value "
                + "appropriate for your fluorophore and emission filter.</p>"
                + "<p><b>Caution:</b> do not simply enter the laser line (e.g. 0.488 or "
                + "0.561 &micro;m) unless the dye's detected emission really peaks at that "
                + "wavelength. The PSF width scales linearly with &lambda;<sub>em</sub> "
                + "(FWHM &asymp; 0.51 &lambda;<sub>em</sub> / NA), so a wrong wavelength "
                + "biases the deconvolution toward under- or over-sharpening.</p>"
                + seeAlso("numericalAperture|Numerical aperture",
                "pixelSize|Pixel size",
                "iterations|Iterations",
                "psfTheory|PSF theory");
    }

    private String bodyNumericalAperture() {
        return "<p>The <b>numerical aperture (NA)</b> of an objective lens defines "
                + "how much light it can collect and its resolving power.</p>"
                + "<p>A higher NA corresponds to a smaller PSF and better resolution. "
                + "Typical values range from 0.4 (low magnification) to 1.49 "
                + "(oil‑immersion TIRF objectives).</p>"
                + "<p>The NA is normally printed on the side of the objective. "
                + "This value is needed to compute the theoretical PSF for deconvolution.</p>"
                + seeAlso("emWavelength|Emission wavelength",
                "pixelSize|Pixel size",
                "iterations|Iterations",
                "psfTheory|PSF theory");
    }

    private String bodyPixelSize() {
        return "<p>The <b>pixel size</b> is the physical size of one pixel in the "
                + "image, expressed in micrometers (&micro;m).</p>"
                + "<p>It can be calculated as:</p>"
                + "<div class='formula'>pixel size (&micro;m) = camera pixel size (&micro;m) "
                + "/ total magnification</div>"
                + "<p>For example, a 6.5 &micro;m camera pixel with 150&times; total "
                + "magnification gives 6.5 / 150 &asymp; 0.0433 &micro;m per pixel.</p>"
                + "<p>This value allows the PSF to be correctly sampled onto the image grid.</p>"
                + seeAlso("emWavelength|Emission wavelength",
                "numericalAperture|Numerical aperture",
                "iterations|Iterations",
                "psfTheory|PSF theory");
    }

    private String bodyIterations() {
        return "<p>The <b>number of iterations</b> controls how many times the "
                + "deconvolution algorithm refines its estimate.</p>"
                + "<ul>"
                + "<li><b>Increase</b> — recovers finer details but may also amplify "
                + "noise and create artifacts (especially in low‑light images).</li>"
                + "<li><b>Decrease</b> — leaves the image closer to the original, with "
                + "less sharpening and less noise amplification.</li>"
                + "</ul>"
                + "<p>The default of 10 iterations is a reasonable starting point for "
                + "most images. You may need to increase it if the image is heavily "
                + "blurred, or decrease it if noise becomes objectionable.</p>"
                + "<p>The iteration number does <b>not</b> affect the PSF itself; it "
                + "only determines how many times the deconvolution algorithm uses the "
                + "PSF to refine the estimate.</p>"
                + seeAlso("emWavelength|Emission wavelength",
                "numericalAperture|Numerical aperture",
                "pixelSize|Pixel size",
                "psfTheory|PSF theory");
    }

    // ---------- New page: PSF theory ----------

    private String bodyPsfTheory() {
        return "<p>The <b>theoretical point spread function (PSF)</b> used by this "
                + "plugin is computed with the <b>scalar Debye approximation</b>, a "
                + "classical model that describes how light from a point source is "
                + "diffracted and focused by an objective lens.</p>"
                + "<p><b>Which wavelength is used?</b> In widefield fluorescence "
                + "microscopy (EPI, TIRF, HILO), the PSF is formed by the <b>emission</b> "
                + "light after the fluorophore has been excited. The excitation wavelength "
                + "only determines how many fluorophores enter the excited state; it is "
                + "blocked by the dichroic mirror and emission filter and does not "
                + "participate in the imaging diffraction. The wavelength in the formula "
                + "below is therefore the <b>emission wavelength</b> "
                + "&lambda;<sub>em</sub>.</p>"
                + "<p>In this approximation, the amplitude of the light field at a point "
                + "(r, z) in the image plane (with r the radial distance from the optical "
                + "axis and z the defocus distance) is given by an integral involving a "
                + "<b>Bessel function</b>:</p>"
                + "<div class='formula'>"
                + "A(r, z) &prop; &int;<sub>0</sub><sup>1</sup> "
                + "J<sub>0</sub>(2&pi; r NA / &lambda;<sub>em</sub> &middot; &rho;) "
                + "&middot; exp(i &middot; 2&pi; z NA&sup2; / &lambda;<sub>em</sub> &middot; &rho;&sup2;) "
                + "&rho; d&rho;"
                + "</div>"
                + "<p>The PSF intensity is then the squared magnitude of this amplitude:</p>"
                + "<div class='formula'>PSF(r, z) = |A(r, z)|&sup2;</div>"
                + "<p><b>Broad emission spectrum.</b> A real fluorophore emits over a "
                + "band of wavelengths, not a single line. Because different emission "
                + "wavelengths are mutually incoherent, the exact effective PSF is a "
                + "spectral weighted average:</p>"
                + "<div class='formula'>"
                + "h<sub>eff</sub>(r) = [&int; W(&lambda;) h(r; &lambda;) d&lambda;] "
                + "/ [&int; W(&lambda;) d&lambda;]"
                + "<br>"
                + "W(&lambda;) = Em(&lambda;) &middot; T<sub>filter</sub>(&lambda;) "
                + "&middot; Q<sub>C</sub>(&lambda;)"
                + "</div>"
                + "<p>This single-wavelength PSF generator approximates that average by "
                + "evaluating h(r; &lambda;) at one representative emission wavelength: "
                + "the emission peak, or the intensity-weighted centroid of the spectrum "
                + "after the emission filter and camera QE. For a narrow emission filter, "
                + "the filter's central wavelength is a good approximation. See the "
                + "<a href='emWavelength'>Emission wavelength</a> page for practical "
                + "guidance.</p>"
                + "<p><b>Note:</b> this model is the widefield camera PSF (EPI/TIRF/HILO). "
                + "In point-scanning confocal, two-photon, or SIM the excitation wavelength "
                + "may enter the effective PSF differently; those modes are not modeled here.</p>"
                + "<p><b>Parameters you provide</b></p>"
                + "<ul>"
                + "<li><b>&lambda;<sub>em</sub></b> &ndash; emission wavelength (&micro;m)</li>"
                + "<li><b>NA</b> &ndash; numerical aperture of the objective</li>"
                + "<li><b>pixel size</b> &ndash; &micro;m per pixel, used to convert "
                + "distances from micrometers to pixels when the continuous PSF is "
                + "sampled onto the discrete image grid</li>"
                + "</ul>"
                + "<p><b>Internal quantities (no user input required)</b></p>"
                + "<ul>"
                + "<li><b>&rho;</b> &ndash; a dimensionless dummy variable of "
                + "integration, the normalized pupil radius (0 at the optical axis, 1 at "
                + "the aperture edge). It is integrated numerically over the fixed "
                + "interval [0, 1] and is not a setting.</li>"
                + "<li>The PSF is sampled on a 129&times;129 pixel grid centered on the "
                + "origin; the pixel size enters only through this sampling, not through "
                + "the physical formula itself.</li>"
                + "</ul>"
                + "<p>Because this is a purely theoretical PSF, it does not account for "
                + "aberrations, refractive index mismatch, or other experimental "
                + "imperfections. It serves as a reasonable starting point when a "
                + "measured PSF is not available.</p>"
                + seeAlso("emWavelength|Emission wavelength",
                "numericalAperture|Numerical aperture",
                "pixelSize|Pixel size")
                + references("<a href='https://doi.org/10.1017/CBO9781139644181'>"
                        + "Born, M., & Wolf, E. (1999). Principles of Optics: "
                        + "Electromagnetic Theory of Propagation, Interference and "
                        + "Diffraction of Light (7th ed.). Cambridge University Press.</a>",
                "<a href='https://doi.org/10.1098/rspa.1959.0200'>"
                        + "Richards, B., & Wolf, E. (1959). Electromagnetic diffraction "
                        + "in optical systems. II. Structure of the image field in an "
                        + "aplanatic system. Proceedings of the Royal Society of London. "
                        + "Series A. Mathematical and Physical Sciences, 253(1274), "
                        + "358&ndash;379.</a>");
    }

    // ---------- recB: Algorithm pages ----------

    private String bodyRichardsonLucy() {
        return "<p><b>Richardson-Lucy (RL)</b> deconvolution assumes that the image "
                + "noise follows a <b>Poisson distribution</b>, which is natural for "
                + "photon‑counting detectors such as CCD/CMOS cameras in fluorescence "
                + "microscopy.</p>"
                + "<p>Key properties:</p>"
                + "<ul>"
                + "<li>Produces non‑negative results automatically.</li>"
                + "<li>Well suited for low‑light, noisy images.</li>"
                + "<li>Converges slowly but reliably for Poisson data.</li>"
                + "</ul>"
                + "<p>Choose RL when your image is dominated by photon noise (dim "
                + "samples, short exposures).</p>"
                + references("<a href='https://doi.org/10.1364/JOSA.62.000055'>"
                        + "Richardson, W. H. (1972). Bayesian-based iterative method of "
                        + "image restoration. Journal of the Optical Society of America, "
                        + "62(1), 55–59.</a>",
                "<a href='https://doi.org/10.1086/111605'>"
                        + "Lucy, L. B. (1974). An iterative technique for the rectification "
                        + "of observed distributions. The Astronomical Journal, 79, 745–754.</a>");
    }

    private String bodyAcceleratedLandweber() {
        return "<p><b>Accelerated Landweber</b> is an iterative method that assumes "
                + "the noise is approximately <b>Gaussian</b> (least‑squares fitting).</p>"
                + "<p>It is often faster than standard Landweber and is well suited for "
                + "images with higher signal‑to‑noise ratios where the noise can be "
                + "modeled as additive Gaussian.</p>"
                + "<p>Key properties:</p>"
                + "<ul>"
                + "<li>Faster convergence than classic Landweber.</li>"
                + "<li>Works well for bright images with moderate noise.</li>"
                + "<li>May introduce ringing if the image does not match the Gaussian "
                + "noise model.</li>"
                + "</ul>"
                + "<p>Choose this algorithm when your image is relatively bright and "
                + "the noise is not strongly Poisson.</p>"
                + references("<a href='https://doi.org/10.2307/2372313'>"
                + "Landweber, L. (1951). An iteration formula for Fredholm integral "
                + "equations of the first kind. American Journal of Mathematics, "
                + "73(3), 615–624.</a>");
    }

    // ---------- recC: PSF output page ----------

    private String bodyShowPsf() {
        return "<p>When this option is selected, the plugin will <b>also</b> output the "
                + "computed theoretical point spread function (PSF) as a separate 16‑bit "
                + "image.</p>"
                + "<p>The PSF image shows the shape and size of the blur kernel used "
                + "during deconvolution. This can be useful for verifying that the optical "
                + "parameters (emission wavelength, NA, pixel size) are correctly set.</p>"
                + "<p>By default this option is <b>unchecked</b> because most users only "
                + "need the deconvolved result.</p>";
    }
}