<script>
    import {m} from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
</script>

<section id="hobbies" class="nav-safe">
    <Title index={5}>{m.myHobbiesHobbies()}</Title>
    <div class="flex flex-row gap-2 h-full">
        <div class="w-1/2 bg-base-200/40 p-4 flex  text-2xl flex-row rounded-box shadow border border-base-300">
            <div class="rotate-270 text-nowrap w-full h-full flex justify-center items-center text-center text-4xl">
                <span>What i ♥️</span>
            </div>
        </div>
        <div class="flex flex-col min-h-full gap-2">
            <div class="flex flex-row gap-2 h-full">
                <div class="w-1/2 bg-base-200/40 p-4 h-full flex flex-col rounded-box shadow border border-base-300">
                    <span class="text-lg">Speedcubing</span>
                    <span>During the corona lockdown i had a lot of time so i started speedcubing, since then it has always been a passion. I'm very keen on learning new algorithms, cube shapes, and improving my solving time.</span>
                </div>
                <div class="w-1/2 bg-base-200/40 h-full p-4 flex flex-col rounded-box shadow border border-base-300">
                    <span class="text-lg">Family & Friends</span>
                    <span>I'm a family person. I have 3 siblings, one brother and two sisters.
                        I enjoy spending time with them. I also like spending time with my friends,
                        bowling, badminton, snowboarding and a lot more are common activities we
                        participate in in our free time. My girlfriend is also a big part of my
                        life and what i life for.</span>
                </div>
            </div>
            <div class="w-full bg-base-200/40 h-full p-4 flex flex-col rounded-box shadow border border-base-300">
                <span class="text-lg">Sports</span>
                <span>Living a healthy life is the key to a happy and long life. Since i've been a child i've done a lot of sport. My favorite sport of all time is Judo, i like the tradition behind it and the way it works. It's an extremely technical sport which is probably why i'm enjoying it so much. I have done it for more than seven years.</span>
            </div>
        </div>
    </div>
</section>
